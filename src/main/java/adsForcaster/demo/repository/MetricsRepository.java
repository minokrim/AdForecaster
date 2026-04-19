package adsForcaster.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import adsForcaster.demo.entity.Metrics;


public interface MetricsRepository extends JpaRepository<Metrics,Long> {
    Optional<Metrics> findByCampaign_Id(Long campaign_Id);
}
