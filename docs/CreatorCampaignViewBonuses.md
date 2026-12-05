

# CreatorCampaignViewBonuses

Stacked bonuses a post earns as its own counted views reach each tier, on top of `perApprovedPostCents`.  - Each tier pays once, as its own ledger entry (cause like `$25 bonus: 20k views`), when the post's views first reach it inside its tracking window (`trackingDays`). - Views of different posts are never added together. Views that drop later never take a paid bonus back. - Bonuses count against `budgetCents` and wait out `holdDays`: before approval they accrue, on approval they become owed. - A tier the remaining budget cannot cover whole waits for a budget raise. - Rejecting the post reverses its bonuses with the rest of its earnings. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**tiers** | [**List&lt;CreatorCampaignViewBonusesTiersInner&gt;**](CreatorCampaignViewBonusesTiersInner.md) | From fewest to most views, each tier above the last. |  |
|**maxCentsPerPost** | **Integer** | The most all tiers together pay one post. The tier that would pass it pays only up to it. Unset means the sum of the tiers. |  [optional] |



