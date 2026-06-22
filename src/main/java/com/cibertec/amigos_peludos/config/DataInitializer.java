package com.cibertec.amigos_peludos.config;

import com.cibertec.amigos_peludos.bean.entity.Dueno;
import com.cibertec.amigos_peludos.bean.entity.Estado;
import com.cibertec.amigos_peludos.bean.entity.Mascota;
import com.cibertec.amigos_peludos.bean.entity.TipoMascota;
import com.cibertec.amigos_peludos.bean.entity.User;
import com.cibertec.amigos_peludos.bean.entity.Veterinario;
import com.cibertec.amigos_peludos.model.AdopcionModel;
import com.cibertec.amigos_peludos.persistence.DuenoRepository;
import com.cibertec.amigos_peludos.persistence.MascotaRepository;
import com.cibertec.amigos_peludos.persistence.UserRepository;
import com.cibertec.amigos_peludos.persistence.VeterinarioRepository;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Profile;
import org.springframework.context.event.EventListener;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Component
@Profile("dev")
@RequiredArgsConstructor
public class DataInitializer {

  private final UserRepository userRepository;
  private final MascotaRepository mascotaRepository;
  private final DuenoRepository duenoRepository;
  private final VeterinarioRepository veterinarioRepository;
  private final PasswordEncoder passwordEncoder;
  private final AdopcionModel adopcionModel;

  @EventListener(ApplicationReadyEvent.class)
  @Transactional
  public void init() {
    try {
      if (userRepository.count() == 0) {
        cargarDatosIniciales();
        log.info("Datos iniciales cargados correctamente");
      }
      adopcionModel.sincronizarAdopcionesAprobadas();
      log.info("Adopciones aprobadas sincronizadas con duenos");
    } catch (Exception ex) {
      log.error("Error en inicializacion: {}", ex.getMessage());
    }
  }

  private void cargarDatosIniciales() {
    userRepository.save(User.builder()
        .username("admin")
        .password(passwordEncoder.encode("admin123"))
        .email("admin@amigospeludos.com")
        .role(User.Role.ADMIN)
        .fechaRegistro(LocalDate.now())
        .build());

    userRepository.save(User.builder()
        .username("rescatista")
        .password(passwordEncoder.encode("rescatista123"))
        .email("rescatista@amigospeludos.com")
        .role(User.Role.RESCATISTA)
        .fechaRegistro(LocalDate.now())
        .build());

    userRepository.save(User.builder()
        .username("adoptante")
        .password(passwordEncoder.encode("adoptante123"))
        .email("adoptante@amigospeludos.com")
        .role(User.Role.ADOPTANTE)
        .fechaRegistro(LocalDate.now())
        .build());

    Dueno dueno = duenoRepository.save(Dueno.builder()
        .dni("12345678")
        .nombre("Elena Rodriguez")
        .email("elena.rod@email.com")
        .telefono("+51 612 345 678")
        .fechaRegistro(LocalDate.now().minusMonths(2))
        .build());

    mascotaRepository.save(Mascota.builder()
        .nombre("Max")
        .tipo(TipoMascota.PERRO)
        .edad("2 años")
        .sexo("Macho")
        .tamanio("Mediano")
        .descripcion("Energetico y jugueton. Le encanta correr en el parque y los mimos.")
        .foto("/mascotas/max.jpg")
        .estado(Estado.EN_ADOPCION)
        .raza("Beagle Mix")
        .etiqueta("Nuevo")
        .ubicacion("Lima")
        .build());

    mascotaRepository.save(Mascota.builder()
        .nombre("Luna")
        .tipo(TipoMascota.GATO)
        .edad("4 años")
        .sexo("Hembra")
        .tamanio("Pequeño")
        .descripcion("Tranquila y observadora. Busca un rincon soleado para sus siestas.")
        .foto("/mascotas/luna.jpg")
        .estado(Estado.URGENTE)
        .raza("Gato Domestico")
        .etiqueta("Urgente")
        .ubicacion("Lima")
        .build());

    mascotaRepository.save(Mascota.builder()
        .nombre("Bruno")
        .tipo(TipoMascota.PERRO)
        .edad("1 año")
        .sexo("Macho")
        .tamanio("Grande")
        .descripcion("Un cachorro lleno de vida que adora nadar y aprender trucos nuevos.")
        .foto("/mascotas/bruno.jpg")
        .estado(Estado.ADOPTADO)
        .raza("Labrador")
        .etiqueta("")
        .ubicacion("Lima")
        .dueno(dueno)
        .build());

    mascotaRepository.save(Mascota.builder()
        .nombre("Nube")
        .tipo(TipoMascota.OTROS)
        .edad("6 meses")
        .sexo("Hembra")
        .tamanio("Pequeño")
        .descripcion("Coneja timida al principio pero muy dulce. Ideal para espacios pequenos.")
        .foto("/mascotas/nube.jpg")
        .estado(Estado.EN_ADOPCION)
        .raza("Conejo Holandes")
        .etiqueta("")
        .ubicacion("Lima")
        .build());

    mascotaRepository.save(Mascota.builder()
        .nombre("Rocky")
        .tipo(TipoMascota.PERRO)
        .edad("3 años")
        .sexo("Macho")
        .tamanio("Mediano")
        .descripcion("Protector y leal. Se lleva bien con ninos y disfruta los paseos largos.")
        .foto("/mascotas/rocky.jpg")
        .estado(Estado.EN_ADOPCION)
        .raza("Pastor Aleman Mix")
        .etiqueta("Nuevo")
        .ubicacion("Lima")
        .build());

    mascotaRepository.save(Mascota.builder()
        .nombre("Mimi")
        .tipo(TipoMascota.GATO)
        .edad("2 años")
        .sexo("Hembra")
        .tamanio("Pequeño")
        .descripcion("Curiosa y carinosa. Le gusta jugar con plumas y dormir en lugares altos.")
        .foto("/mascotas/mimi.jpg")
        .estado(Estado.EN_ADOPCION)
        .raza("Siames")
        .etiqueta("")
        .ubicacion("Callao")
        .build());

    mascotaRepository.save(Mascota.builder()
        .nombre("Toby")
        .tipo(TipoMascota.PERRO)
        .edad("5 años")
        .sexo("Macho")
        .tamanio("Pequeño")
        .descripcion("Tranquilo y obediente. Perfecto para departamentos pequenos.")
        .foto("/mascotas/toby.jpg")
        .estado(Estado.URGENTE)
        .raza("Chihuahua")
        .etiqueta("Urgente")
        .ubicacion("Lima")
        .build());

    mascotaRepository.save(Mascota.builder()
        .nombre("Coco")
        .tipo(TipoMascota.AVE)
        .edad("1 año")
        .sexo("Macho")
        .tamanio("Pequeño")
        .descripcion("Colorido y sociable. Repite palabras y le encanta la compania.")
        .foto("/mascotas/coco-cacatua.jpg")
        .estado(Estado.EN_ADOPCION)
        .raza("Cacatua")
        .etiqueta("Nuevo")
        .ubicacion("Surco")
        .build());

    mascotaRepository.save(Mascota.builder()
        .nombre("Pelusa")
        .tipo(TipoMascota.GATO)
        .edad("8 meses")
        .sexo("Hembra")
        .tamanio("Pequeño")
        .descripcion("Juguetona y mimosa. Busca una familia paciente que la ayude a confiar.")
        .foto("/mascotas/pelusa.jpg")
        .estado(Estado.EN_ADOPCION)
        .raza("Angora Mix")
        .etiqueta("")
        .ubicacion("Lima")
        .build());

    mascotaRepository.save(Mascota.builder()
        .nombre("Simba")
        .tipo(TipoMascota.PERRO)
        .edad("4 años")
        .sexo("Macho")
        .tamanio("Grande")
        .descripcion("Fuerte pero noble. Necesita espacio y ejercicio diario.")
        .foto("/mascotas/simba.jpg")
        .estado(Estado.EN_ADOPCION)
        .raza("Husky Siberiano")
        .etiqueta("")
        .ubicacion("San Miguel")
        .build());

    mascotaRepository.save(Mascota.builder()
        .nombre("Kira")
        .tipo(TipoMascota.GATO)
        .edad("3 años")
        .sexo("Hembra")
        .tamanio("Mediano")
        .descripcion("Independiente y elegante. Ideal para personas que trabajan fuera de casa.")
        .foto("/mascotas/kira.jpg")
        .estado(Estado.URGENTE)
        .raza("Bengala")
        .etiqueta("Urgente")
        .ubicacion("Lima")
        .build());

    mascotaRepository.save(Mascota.builder()
        .nombre("Oreo")
        .tipo(TipoMascota.PERRO)
        .edad("2 años")
        .sexo("Macho")
        .tamanio("Mediano")
        .descripcion("Amigable con todos. Le encanta jugar a buscar la pelota.")
        .foto("/mascotas/oreo.jpg")
        .estado(Estado.EN_ADOPCION)
        .raza("Border Collie Mix")
        .etiqueta("Nuevo")
        .ubicacion("Miraflores")
        .build());

    mascotaRepository.save(Mascota.builder()
        .nombre("Lola")
        .tipo(TipoMascota.PERRO)
        .edad("6 años")
        .sexo("Hembra")
        .tamanio("Mediano")
        .descripcion("Calmada y educada. Ya esta esterilizada y lista para un hogar definitivo.")
        .foto("/mascotas/lola.jpg")
        .estado(Estado.EN_ADOPCION)
        .raza("Cocker Spaniel")
        .etiqueta("")
        .ubicacion("Lima")
        .build());

    mascotaRepository.save(Mascota.builder()
        .nombre("Pipo")
        .tipo(TipoMascota.OTROS)
        .edad("1 año")
        .sexo("Macho")
        .tamanio("Pequeño")
        .descripcion("Conejo sociable y limpio. Come heno y verduras, facil de cuidar.")
        .foto("/mascotas/pipo.jpg")
        .estado(Estado.EN_ADOPCION)
        .raza("Conejo Enano")
        .etiqueta("Nuevo")
        .ubicacion("La Molina")
        .build());

    mascotaRepository.save(Mascota.builder()
        .nombre("Nina")
        .tipo(TipoMascota.GATO)
        .edad("5 años")
        .sexo("Hembra")
        .tamanio("Mediano")
        .descripcion("Senior dulce que busca un hogar tranquilo para sus ultimos anos felices.")
        .foto("/mascotas/nina.jpg")
        .estado(Estado.EN_ADOPCION)
        .raza("Persa Mix")
        .etiqueta("")
        .ubicacion("Lima")
        .build());

    veterinarioRepository.save(Veterinario.builder()
        .dni("87654321")
        .nombre("Dr. Carlos Mendez")
        .especialidad("Cirugia")
        .clinica("Clinica San Roque")
        .calificacion(4.9)
        .resenas(128)
        .foto("/veterinarios/carlos-mendez.jpg")
        .fechaRegistro(LocalDate.now().minusYears(1))
        .pacientesFrecuentes("Perros, Gatos")
        .build());

    veterinarioRepository.save(Veterinario.builder()
        .dni("11223344")
        .nombre("Dra. Sofia Vargas")
        .especialidad("Dermatologia")
        .clinica("Pet Care Center")
        .calificacion(4.8)
        .resenas(95)
        .foto("/veterinarios/sofia-vargas.jpg")
        .fechaRegistro(LocalDate.now().minusMonths(8))
        .pacientesFrecuentes("Gatos, Aves")
        .build());
  }
}