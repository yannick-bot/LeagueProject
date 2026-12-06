package champion;

import org.springframework.data.jpa.repository.JpaRepository;

interface ChampionRepository extends JpaRepository<Champion, Long> {
}
