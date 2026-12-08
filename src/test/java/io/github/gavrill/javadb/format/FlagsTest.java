package io.github.gavrill.javadb.format;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Tests para la clase Flags
 */
public class FlagsTest {

  @Test
  void banderaDeTombstoneApagadaDeberiaRegresarFalse() {
    int flags = 0;
    assertFalse(Flags.esTombstone(flags));
  }

  @Test
  void banderaDeTombstoneEncendidaDeberiaRegresarTrue() {
    int flags = 0;
    flags = Flags.encenderBanderas(flags, Flags.TOMBSTONE);
    assertTrue(Flags.esTombstone(flags));
  }

  @Test
  void todosLosBitsEncendidosDeberiaDeSeguirSiendoTombstone() {
    int flags = 65535;
    assertTrue(Flags.esTombstone(flags));
  }

  @Test
  void tombstoneJuntoAOtrosBitsDebeDeRegresarTrue() {
    int flags = 3; // 3 es 0b11, tombstone 0b01
    assertTrue(Flags.esTombstone(flags));
  }

  @Test
  void tombstoneValeExactamenteUno() {
    assertTrue(Flags.esTombstone(1));
  }

  @Test
  void encenderBanderasSinArgumentosNoCambiaSuArgumento() {
    int flags = 1;
    assertEquals(flags, Flags.encenderBanderas(flags));
  }

  @Test
  void encenderUnaBanderaNoAlteraLosDemasBits() {
    int flags = 2; // 2 es 0b10, tombstone 0b01, al encender ese bit en 2, deberia ser igual a 3
                   // (0b11)
    flags = Flags.encenderBanderas(flags, Flags.TOMBSTONE);
    assertEquals(flags, 3);
  }

  @Test
  void encenderUnaMismaBanderaVariasVecesNoCambiaElResultado() {
    int flags = 0;
    int segundaFlags = 0;

    flags = Flags.encenderBanderas(flags, Flags.TOMBSTONE);
    flags = Flags.encenderBanderas(flags, Flags.TOMBSTONE);
    segundaFlags = Flags.encenderBanderas(segundaFlags, Flags.TOMBSTONE);

    assertEquals(flags, segundaFlags);
  }

  @Test
  void encenderVariasBanderasAlMismoTiempoNoAfectaOtrasBanderas() {
    int flags = 0;
    flags = Flags.encenderBanderas(flags, 2, 4); // 2 es 0b10, 4 es 0b100, encender las dos deberia dar 0b110 lo que es
                                                 // igual a 6
    assertEquals(flags, 6);
  }

  @Test
  void elBordeInferiorNoDeberiaDeTirarException() {
    assertDoesNotThrow(() -> {
      Flags.aShort(0);
    });
  }

  @Test
  void elBordeSuperiorNoDeberiaDeTirarException() {
    assertDoesNotThrow(() -> {
      Flags.aShort(65535);
    });
  }

  @Test
  void valoresNegativosDeberianTirarException() {
    assertThrows(IllegalArgumentException.class, () -> {
      Flags.aShort(-20);
    });
  }

  @Test
  void valoresEncimaDelMaximoDeberianTirarException() {
    assertThrows(IllegalArgumentException.class, () -> {
      Flags.aShort(80000);
    });
  }

  @Test
  void desdeShortDeCeroDeberiaRegresarCero() {
    assertEquals(0, Flags.desdeShort((short) 0));
  }

  @Test
  void desdeShortDeUnValorPositivoDeberiaConservarloSinCambios() {
    assertEquals(1, Flags.desdeShort((short) 1));
    assertEquals(255, Flags.desdeShort((short) 255));
    assertEquals(32767, Flags.desdeShort((short) 0x7FFF));
  }

  @Test
  void desdeShortDelBit15DeberiaRegresarUnValorPositivo() {
    assertEquals(32768, Flags.desdeShort(Short.MIN_VALUE));
  }

  @Test
  void desdeShortConTodosLosBitsEncendidosDeberiaRegresar65535() {
    assertEquals(65535, Flags.desdeShort((short) -1));
  }

  @Test
  void desdeShortNuncaDeberiaRegresarUnValorNegativo() {
    for (int i = Short.MIN_VALUE; i <= Short.MAX_VALUE; i++) {
      int resultado = Flags.desdeShort((short) i);
      assertTrue(resultado >= 0 && resultado <= 65535, "Fuera de rango con la entrada " + i);
    }
  }

  @Test
  void desdeShortDeberiaRecuperarCualquierPatronDeBits() {
    for (int i = 0; i <= 65535; i++) {
      assertEquals(i, Flags.desdeShort((short) i), "Falla con el valor " + i);
    }
  }
}
