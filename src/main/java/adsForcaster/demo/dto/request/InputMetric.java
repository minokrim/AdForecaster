package adsForcaster.demo.dto.request;

public class InputMetric {
    private Long id;
    private Long campaign_Id;
    private int impressions;
    private int reach;
    private int Click_through_rate;
    private int cost_per_click;
    private int conversion_rate;
    private int return_on_ad_spent;
    private int engagement_rent;
    private int frequency;
    
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Long getCampaign_Id() {
        return campaign_Id;
    }
    public void setCampaign_Id(Long campaign_Id) {
        this.campaign_Id = campaign_Id;
    }
    public int getImpressions() {
        return impressions;
    }
    public void setImpressions(int impressions) {
        this.impressions = impressions;
    }
    public int getReach() {
        return reach;
    }
    public void setReach(int reach) {
        this.reach = reach;
    }
    public int getClick_through_rate() {
        return Click_through_rate;
    }
    public void setClick_through_rate(int click_through_rate) {
        Click_through_rate = click_through_rate;
    }
    public int getCost_per_click() {
        return cost_per_click;
    }
    public void setCost_per_click(int cost_per_click) {
        this.cost_per_click = cost_per_click;
    }
    public int getConversion_rate() {
        return conversion_rate;
    }
    public void setConversion_rate(int conversion_rate) {
        this.conversion_rate = conversion_rate;
    }
    public int getReturn_on_ad_spent() {
        return return_on_ad_spent;
    }
    public void setReturn_on_ad_spent(int return_on_ad_spent) {
        this.return_on_ad_spent = return_on_ad_spent;
    }
    public int getEngagement_rent() {
        return engagement_rent;
    }
    public void setEngagement_rent(int engagement_rent) {
        this.engagement_rent = engagement_rent;
    }
    public int getFrequency() {
        return frequency;
    }
    public void setFrequency(int frequency) {
        this.frequency = frequency;
    }

    
}
