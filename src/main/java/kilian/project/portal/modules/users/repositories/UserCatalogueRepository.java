package kilian.project.portal.modules.users.repositories;

import kilian.project.portal.modules.users.entities.UserCatalogue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserCatalogueRepository extends JpaRepository<UserCatalogue, Long> {
    UserCatalogue findByName(String name);
    UserCatalogue findFirstByName(String name);
} 