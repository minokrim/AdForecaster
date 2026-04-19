package adsForcaster.demo.services;

import java.util.Optional;

import org.springframework.stereotype.Service;

import adsForcaster.demo.dto.request.CreateCampaign;
import adsForcaster.demo.entity.Campaign;
import adsForcaster.demo.repository.CampaignRepository;
import jakarta.transaction.Transactional;

@Service
public class CampaignService {

    private final CampaignRepository campaignRepository;

    public CampaignService(CampaignRepository campaignRepository){
        this.campaignRepository=campaignRepository;
    }

    @Transactional
    public Campaign createCampaign(CreateCampaign request){

        Campaign campaign= new Campaign();

        campaign.setName(request.getName());
        campaign.setBudget(request.getBudget());
        campaign.setStatus(request.isStatus());

        return campaignRepository.save(campaign);
    }

    public Campaign getCampaign(Long id){
        return campaignRepository.findById(id).orElseThrow(() -> new RuntimeException("Campaign not found"));
    }
}
