package adsForcaster.demo.services;

import org.springframework.data.geo.Metric;
import org.springframework.stereotype.Service;

import adsForcaster.demo.dto.request.InputMetric;
import adsForcaster.demo.entity.Metrics;
import adsForcaster.demo.repository.MetricsRepository;
import jakarta.transaction.Transactional;

@Service
public class MetricService {
    public final MetricsRepository metricsRepository;

    public MetricService(MetricsRepository metricsRepository){
        this.metricsRepository=metricsRepository;
    }

    @Transactional
    public Metrics inputMetrics(InputMetric request){
        Metrics metrics=new Metrics();

        metrics.setCampaign_Id(request.getCampaign_Id());
        metrics.setClick_through_rate(request.getClick_through_rate());
        metrics.setConversion_rate(request.getConversion_rate());
        metrics.setCost_per_click(request.getCost_per_click());
        metrics.setEngagement_rent(request.getEngagement_rent());
        metrics.setFrequency(request.getFrequency());
        metrics.setImpressions(request.getImpressions());
        metrics.setReach(request.getReach());
        metrics.setReturn_on_ad_spent(request.getReturn_on_ad_spent());

        return metricsRepository.save(metrics);
    }

    public Metrics getCampaignMetric(Long campaignId){
        return metricsRepository.findByCampaign_Id(campaignId).orElseThrow(()->new RuntimeException("Metrics not forund for campaign"));
    }
}
