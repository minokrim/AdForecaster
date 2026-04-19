package adsForcaster.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import adsForcaster.demo.entity.Campaign;

/**
 * Repository for Campaign entity operations.
 * Provides CRUD operations and custom query methods.
 */
public interface CampaignRepository extends JpaRepository<Campaign,Long> {

}
