import importlib.util
import unittest
from pathlib import Path

spec = importlib.util.spec_from_file_location(
    'normalize', Path(__file__).with_name('normalize-spec-for-java.py')
)
normalize = importlib.util.module_from_spec(spec)
spec.loader.exec_module(normalize)


class EnumArrayTest(unittest.TestCase):
    def test_enum_arrays_use_lists_without_losing_enum_values(self):
        schema = {'type': 'array', 'uniqueItems': True,
                  'items': {'type': 'string', 'enum': ['whatsapp', 'messenger']}}
        normalize.collapse_unexpressible_unions(schema, '$', [])
        self.assertNotIn('uniqueItems', schema)
        self.assertEqual(schema['items']['enum'], ['whatsapp', 'messenger'])

    def test_non_enum_arrays_keep_set_semantics(self):
        schema = {'type': 'array', 'uniqueItems': True, 'items': {'type': 'string'}}
        normalize.collapse_unexpressible_unions(schema, '$', [])
        self.assertTrue(schema['uniqueItems'])


class MapUnionTest(unittest.TestCase):
    def test_a_string_or_free_form_object_union_is_collapsed(self):
        schema = {'anyOf': [{'type': 'string'},
                            {'type': 'object', 'additionalProperties': {}}]}
        collapsed = []
        normalize.collapse_unexpressible_unions(schema, '$', collapsed)
        self.assertNotIn('anyOf', schema)
        self.assertEqual(collapsed, ['$.anyOf'])

    def test_a_union_of_closed_objects_is_kept(self):
        schema = {'anyOf': [{'type': 'string'},
                            {'type': 'object', 'additionalProperties': False}]}
        normalize.collapse_unexpressible_unions(schema, '$', [])
        self.assertIn('anyOf', schema)


class NumberLiteralTest(unittest.TestCase):
    def test_integral_number_consts_and_enums_become_integers(self):
        schema = {'anyOf': [{'type': 'number', 'const': 18},
                            {'type': 'number', 'enum': [0, 300.0]}]}
        normalize.collapse_unexpressible_unions(schema, '$', [])
        self.assertEqual([b['type'] for b in schema['anyOf']], ['integer', 'integer'])

    def test_fractional_number_enums_stay_numbers(self):
        schema = {'type': 'number', 'enum': [0.5, 1]}
        normalize.collapse_unexpressible_unions(schema, '$', [])
        self.assertEqual(schema['type'], 'number')


if __name__ == '__main__':
    unittest.main()
