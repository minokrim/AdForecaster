package adsForcaster.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import adsForcaster.demo.dto.request.CreateCampaign;
import adsForcaster.demo.entity.Campaign;
import adsForcaster.demo.services.CampaignService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/campaigns")
public class CampaignController {
    
    private final CampaignService campaignService;

    public CampaignController(CampaignService campaignService){
        this.campaignService=campaignService;
    }

    @PostMapping()   
    public ResponseEntity<Campaign> createCampaign(@RequestBody CreateCampaign newCampaign){
        
        Campaign res=campaignService.createCampaign(newCampaign);

        return ResponseEntity.ok(res);
    }

    @GetMapping("/{id}")
    public ResponseEntity <Campaign> getCampaign(@PathVariable Long id) {
        Campaign res=campaignService.getCampaign(id);

        return ResponseEntity.ok(res);

    }
    
}
