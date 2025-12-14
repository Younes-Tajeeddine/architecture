package net.younes.commandeservice.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "livraison-service", url = "http://localhost:8084")
public interface LivraisonRestClient {

    @PostMapping("/livraisons")
    void createLivraison(@RequestParam("commandeId") Long commandeId, 
                         @RequestParam("customerId") Long customerId,
                         @RequestParam("address") String address,
                         @RequestParam("datePrevu") String datePrevu);
}
