package adsForcaster.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import adsForcaster.demo.dto.request.InputMetric;
import adsForcaster.demo.entity.Metrics;
import adsForcaster.demo.services.MetricService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/metrics")
public class MetricController {

    private final MetricService metricService;

    public MetricController(MetricService metricService){
        this.metricService=metricService;
    }

    @PostMapping()
    public ResponseEntity<Metrics> insertMetrics(@RequestBody InputMetric metric) {

        Metrics res=metricService.inputMetrics(metric);
        
        return ResponseEntity.ok(res);
    }

    @GetMapping("/{campaignId}")
    public ResponseEntity <Metrics> getCampaignMetric(@PathVariable Long campaignId) {
        
        Metrics res=metricService.getCampaignMetric(campaignId);

        return ResponseEntity.ok(res);
    }
    
    
}
