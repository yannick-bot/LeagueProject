package champion;

import org.springframework.stereotype.Service;

@Service
public class ChampionServiceImpl implements ChampionService {

    private final ChampionRepository championRepository;

    public ChampionServiceImpl(ChampionRepository championRepository) {
        this.championRepository = championRepository;
    }
}
