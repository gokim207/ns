package dgsw.hs.kr.ns.domain.repository;

import dgsw.hs.kr.ns.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserJpaRepo extends JpaRepository<User, Long> {
}
