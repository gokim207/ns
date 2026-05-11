package dgsw.hs.kr.ns.domain.repository;

import dgsw.hs.kr.ns.domain.entity.Supplement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplementRepo extends JpaRepository<Supplement, Long> {
}
