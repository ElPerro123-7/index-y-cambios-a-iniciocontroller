package pe.com.pukaraladrillos.restcontroller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.com.pukaraladrillos.dto.LoginRequestDTO;
import pe.com.pukaraladrillos.dto.LoginResponseDTO;
import pe.com.pukaraladrillos.security.EmpleadoUserDetails;
import pe.com.pukaraladrillos.security.JwtService;

@RestController
@RequestMapping("/api/auth")
public class AuthRestController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthRestController(AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsuario(), request.getClave()));

        EmpleadoUserDetails userDetails = (EmpleadoUserDetails) authentication.getPrincipal();
        String token = jwtService.generateToken(userDetails);

        LoginResponseDTO response = new LoginResponseDTO(
                token,
                "Bearer",
                userDetails.getCodigo(),
                userDetails.getUsuario(),
                userDetails.getNombrecompleto(),
                userDetails.getRol());

        return ResponseEntity.ok(response);
    }
}