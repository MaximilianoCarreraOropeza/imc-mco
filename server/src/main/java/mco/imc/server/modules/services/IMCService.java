package mco.imc.server.modules.services;

import mco.imc.server.modules.models.IMCDto;
import mco.imc.server.utils.APIResponse;
import mco.imc.server.utils.TypeResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class IMCService {
    public ResponseEntity<APIResponse> calcularIMC(IMCDto dto) {
        double peso = dto.getPeso();
        double altura = dto.getAltura();
        double imc = peso / (altura * altura);
        if (altura <= 0) {
            return new ResponseEntity<>(new APIResponse(TypeResponse.WARNING, "Altura debe ser mayor a 0", null), HttpStatus.BAD_REQUEST);
        }
        if (peso <= 0) {
            return new ResponseEntity<>(new APIResponse(TypeResponse.WARNING, "Peso debe ser mayor a 0", null), HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(new APIResponse(TypeResponse.SUCCESS, "Cálculo de IMC exitoso", imc), HttpStatus.OK);
    }
}
