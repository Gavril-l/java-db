package io.github.gavrill.javadb.storage;

import io.github.gavrill.javadb.api.Almacen;
import static org.junit.jupiter.api.Assertions.*;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;

/**
 * Tests para la clase EnvoltorioLlave
 */
class EnvoltorioLlaveTest {

  @Test
  void nullEnConstructorLanzaIllegalArgumentException() {
    assertThrows(IllegalArgumentException.class, () -> {
      new EnvoltorioLlave(null);
    });
  }

  @Test
  void llaveVaciaEnConstructorLanzaIllegalArgumentException() {
    assertThrows(IllegalArgumentException.class, () -> {
      byte[] bytes = new byte[0];
      new EnvoltorioLlave(bytes);
    });
  }

  @Test
  void llaveMasGrandeQueElMaximoLanzaIllegalArgumentException() {
    assertThrows(IllegalArgumentException.class, () -> {
      byte[] bytes = new byte[Almacen.KEY_MAX_SIZE + 1];
      new EnvoltorioLlave(bytes);
    });
  }

  @Test
  void llaveDeUnByteNoDeberiaLanzarIllegalArgumentException() {
    assertDoesNotThrow(() -> {
      byte[] bytes = new byte[1];
      new EnvoltorioLlave(bytes);
    });
  }

  @Test
  void llaveDeTamanoMaximoNoDeberiaLanzarIllegalArgumentException() {
    assertDoesNotThrow(() -> {
      byte[] bytes = new byte[Almacen.KEY_MAX_SIZE];
      new EnvoltorioLlave(bytes);
    });
  }

  @Test
  void dosLlavesDelMismoContenidoDeberianSerIguales() {
    byte[] llaveBytes = "Prueba".getBytes(StandardCharsets.UTF_8);
    byte[] segundaLlaveBytes = "Prueba".getBytes(StandardCharsets.UTF_8);
    EnvoltorioLlave llave = new EnvoltorioLlave(llaveBytes);
    EnvoltorioLlave segundaLlave = new EnvoltorioLlave(segundaLlaveBytes);
    assertTrue(llave.equals(segundaLlave));
  }

  @Test
  void dosLlavesDelMismoContenidoDeberianTenerElMismoHashCode() {
    byte[] llaveBytes = "Prueba".getBytes(StandardCharsets.UTF_8);
    byte[] segundaLlaveBytes = "Prueba".getBytes(StandardCharsets.UTF_8);
    EnvoltorioLlave llave = new EnvoltorioLlave(llaveBytes);
    EnvoltorioLlave segundaLlave = new EnvoltorioLlave(segundaLlaveBytes);
    assertEquals(llave.hashCode(), segundaLlave.hashCode());
  }

  @Test
  void dosLlavesDeContenidoDiferenteDeberianSerDiferentes() {
    byte[] llaveBytes = { 1, 2 };
    byte[] segundaLlaveBytes = { 1, 2, 3 };
    EnvoltorioLlave llave = new EnvoltorioLlave(llaveBytes);
    EnvoltorioLlave segundaLlave = new EnvoltorioLlave(segundaLlaveBytes);
    assertFalse(llave.equals(segundaLlave));
  }

  @Test
  void dosLlavesDeMismaLongitudYContenidoDiferenteDeberianSerDiferentes() {
    byte[] llaveBytes = { 1, 2, 4 };
    byte[] segundaLlaveBytes = { 1, 2, 3 };
    EnvoltorioLlave llave = new EnvoltorioLlave(llaveBytes);
    EnvoltorioLlave segundaLlave = new EnvoltorioLlave(segundaLlaveBytes);
    assertFalse(llave.equals(segundaLlave));
  }

  @Test
  void compararUnEnvoltorioConNullDeberiaRegresarFalso() {
    byte[] llaveBytes = "Prueba".getBytes(StandardCharsets.UTF_8);
    EnvoltorioLlave llave = new EnvoltorioLlave(llaveBytes);
    assertFalse(llave.equals(null));
  }

  @Test
  void compararConOtroTipoDeberiaRegresarFalso() {
    byte[] llaveBytes = "Prueba".getBytes(StandardCharsets.UTF_8);
    EnvoltorioLlave llave = new EnvoltorioLlave(llaveBytes);
    assertFalse(llave.equals("Prueba"));
  }

  @Test
  void unaInstanciaDeberiaSerIgualAEllaMisma() {
    byte[] llaveBytes = "Prueba".getBytes(StandardCharsets.UTF_8);
    EnvoltorioLlave llave = new EnvoltorioLlave(llaveBytes);
    assertTrue(llave.equals(llave));
  }

  @Test
  void dosLlavesDiferentesPuedenLlegarATenerElMismoHash() {
    byte[] llaveBytes = { 1, 0 };
    byte[] segundaLlaveBytes = { 0, 31 };
    EnvoltorioLlave llave = new EnvoltorioLlave(llaveBytes);
    EnvoltorioLlave segundaLlave = new EnvoltorioLlave(segundaLlaveBytes);
    assertEquals(llave.hashCode(), segundaLlave.hashCode());
  }

  @Test
  void dosLlavesConUnMismoHashDeberianSerDiferentes() {
    byte[] llaveBytes = { 1, 0 };
    byte[] segundaLlaveBytes = { 0, 31 };
    EnvoltorioLlave llave = new EnvoltorioLlave(llaveBytes);
    EnvoltorioLlave segundaLlave = new EnvoltorioLlave(segundaLlaveBytes);
    assertFalse(llave.equals(segundaLlave));
  }

  @Test
  void dosLlavesComparandoseEntreSiDeberianDarElMismoResultado() {
    byte[] llaveBytes = { 1, 0 };
    byte[] segundaLlaveBytes = { 0, 31 };
    EnvoltorioLlave llave = new EnvoltorioLlave(llaveBytes);
    EnvoltorioLlave segundaLlave = new EnvoltorioLlave(segundaLlaveBytes);
    assertEquals(llave.equals(segundaLlave), segundaLlave.equals(llave));
  }

  @Test
  void unaLlaveDeberiaRegresarElMismoContenidoQueSeLePasoOriginalmente() {
    byte[] llaveBytes = "Prueba".getBytes(StandardCharsets.UTF_8);
    EnvoltorioLlave llave = new EnvoltorioLlave(llaveBytes);
    assertArrayEquals(llaveBytes, llave.getKey());
  }

  @Test
  void unaLlaveDeberiaRegresarUnArregloDeReferenciaDistintaCadaVez() {
    byte[] llaveBytes = "Prueba".getBytes(StandardCharsets.UTF_8);
    EnvoltorioLlave llave = new EnvoltorioLlave(llaveBytes);
    assertFalse(llave.getKey().equals(llave.getKey()));
  }

  @Test
  void modificarElArregloOriginalDespuesDeCrearElEnvoltorioNoDeberiaCambiarElEnvoltorio() {
    byte[] llaveBytes = "Prueba".getBytes(StandardCharsets.UTF_8);
    byte[] segundaLlaveBytes = "Prueba".getBytes(StandardCharsets.UTF_8);
    EnvoltorioLlave llave = new EnvoltorioLlave(llaveBytes);
    EnvoltorioLlave segundaLlave = new EnvoltorioLlave(segundaLlaveBytes);
    llaveBytes[0] = 81;
    assertTrue(llave.equals(segundaLlave));
  }

  @Test
  void modificarElArregloQueRegresaElEnvoltorioNoDeberiaModificarElEnvoltorio() {
    byte[] llaveBytes = "Prueba".getBytes(StandardCharsets.UTF_8);
    byte[] segundaLlaveBytes = "Prueba".getBytes(StandardCharsets.UTF_8);
    EnvoltorioLlave llave = new EnvoltorioLlave(llaveBytes);
    EnvoltorioLlave segundaLlave = new EnvoltorioLlave(segundaLlaveBytes);
    byte[] llaveDevuelta = llave.getKey();
    llaveDevuelta[0] = 81;
    assertTrue(llave.equals(segundaLlave));
  }

  @Test
  void deberiaSerPosibleAccederAlElementoGuardadoEnUnHashMapConLlavesEquivalentes() {
    Map<EnvoltorioLlave, String> mapa = new HashMap<>();
    byte[] llaveBytes = "Prueba".getBytes(StandardCharsets.UTF_8);
    byte[] segundaLlaveBytes = "Prueba".getBytes(StandardCharsets.UTF_8);
    EnvoltorioLlave llave = new EnvoltorioLlave(llaveBytes);
    EnvoltorioLlave segundaLlave = new EnvoltorioLlave(segundaLlaveBytes);
    mapa.put(llave, "Pasaste la Prueba");
    assertEquals(mapa.get(llave), mapa.get(segundaLlave));
  }

  @Test
  void cambiarUnValorEnUnMapaConUnaLlaveEquivalenteDeberiaSobreEscribirElValorYNoDuplicar() {
    Map<EnvoltorioLlave, String> mapa = new HashMap<>();
    byte[] llaveBytes = "Prueba".getBytes(StandardCharsets.UTF_8);
    byte[] segundaLlaveBytes = "Prueba".getBytes(StandardCharsets.UTF_8);
    EnvoltorioLlave llave = new EnvoltorioLlave(llaveBytes);
    EnvoltorioLlave segundaLlave = new EnvoltorioLlave(segundaLlaveBytes);
    mapa.put(llave, "Esta es la prueba");
    mapa.put(segundaLlave, "No, esta es la verdadera prueba");
    assertEquals(1, mapa.size());
  }

  @Test
  void dosLlavesDistintasConvivenEnElMismoMapa() {
    Map<EnvoltorioLlave, String> mapa = new HashMap<>();
    byte[] llaveBytes = "Prueba".getBytes(StandardCharsets.UTF_8);
    byte[] segundaLlaveBytes = "Otra Prueba".getBytes(StandardCharsets.UTF_8);
    EnvoltorioLlave llave = new EnvoltorioLlave(llaveBytes);
    EnvoltorioLlave segundaLlave = new EnvoltorioLlave(segundaLlaveBytes);
    mapa.put(llave, "Esta es la prueba");
    mapa.put(segundaLlave, "Esta tambien es la prueba");
    assertEquals(2, mapa.size());
  }

  @Test
  void dosLlavesDeMismoHashPeroDiferentesDeberianRecuperarDatosDiferentesEnUnMapa() {
    Map<EnvoltorioLlave, String> mapa = new HashMap<>();
    byte[] llaveBytes = { 1, 0 };
    byte[] segundaLlaveBytes = { 0, 31 };
    EnvoltorioLlave llave = new EnvoltorioLlave(llaveBytes);
    EnvoltorioLlave segundaLlave = new EnvoltorioLlave(segundaLlaveBytes);
    mapa.put(llave, "Esta es la prueba");
    mapa.put(segundaLlave, "Esta tambien es la prueba");
    assertNotEquals(mapa.get(llave), mapa.get(segundaLlave));
  }

  @Test
  void modificarElArregloOriginalNoDeberiaPerderLaEntradaDelMapa() {
    Map<EnvoltorioLlave, String> mapa = new HashMap<>();
    byte[] bytes = { 1, 2, 3 };
    EnvoltorioLlave llave = new EnvoltorioLlave(bytes);
    mapa.put(llave, "valor");
    bytes[0] = 3;
    byte[] segundosBytes = { 1, 2, 3 };
    EnvoltorioLlave segundaLlave = new EnvoltorioLlave(segundosBytes);
    assertEquals("valor", mapa.get(segundaLlave));
  }

  @Test
  void llavesConBytesNegativosDeberianCompararsePorContenido() {
    byte[] bytes = { (byte) 0xff, (byte) 0x80, 2 };
    byte[] segundosBytes = { (byte) 0xff, (byte) 0x80, 2 };
    EnvoltorioLlave llave = new EnvoltorioLlave(bytes);
    EnvoltorioLlave segundaLlave = new EnvoltorioLlave(segundosBytes);
    byte[] tercerosBytes = { (byte) 0xff, (byte) 0x7F, 2 };
    EnvoltorioLlave terceraLlave = new EnvoltorioLlave(tercerosBytes);
    assertEquals(llave, segundaLlave);
    assertEquals(llave.hashCode(), segundaLlave.hashCode());
    assertNotEquals(llave, terceraLlave);
  }
}
