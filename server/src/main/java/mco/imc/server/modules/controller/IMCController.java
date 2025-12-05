package mco.imc.server.modules.controller;

import mco.imc.server.modules.models.IMCDto;
import mco.imc.server.modules.services.IMCService;
import mco.imc.server.utils.APIResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class IMCController {
    private IMCService imcService;

    @Autowired
    public IMCController(IMCService imcService) {
        this.imcService = imcService;
    }

    @PostMapping("/imc")
    public ResponseEntity<APIResponse> calcularIMC(@RequestBody IMCDto dto) {
        return imcService.calcularIMC(dto);
    }
}
