package dgsw.hs.kr.ns.domain.repository;

import dgsw.hs.kr.ns.domain.entity.Supplement;
import dgsw.hs.kr.ns.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SupplementJpaRepo extends JpaRepository<Supplement, Long> {
    List<Supplement> findByUser(User user);

    Optional<Supplement> findByIdAndUser(Long id, User user);
}
