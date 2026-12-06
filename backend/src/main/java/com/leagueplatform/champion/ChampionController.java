package champion;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChampionController {

    private final ChampionService championService;

    public ChampionController(ChampionService championService) {
        this.championService = championService;
    }
}
