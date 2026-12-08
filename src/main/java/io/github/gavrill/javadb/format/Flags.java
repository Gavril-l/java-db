package io.github.gavrill.javadb.format;

/**
 * Clase para la especificacion y manejo de banderas bitmask en registros.
 */
public final class Flags {

  // TODO: Verificar bits reservados
  private static final int MAX_VALOR = 65535;

  /**
   * Valor que define si un registro esta eliminado {@value}.
   */
  public static final int TOMBSTONE = 1 << 0;

  private Flags() {
  }

  /**
   * Enciende las banderas en el int pasado como argumento.
   *
   * <p>
   * Consideraciones:
   *
   * <ul>
   * <li>Las banderas deberan sacarse de las constantes estaticas de esta clase.
   * <li>Multiples banderas pueden ser pasadas como argumento sin problema.
   * </ul>
   *
   * @param flags      Un int que se usara como bitmask
   * @param constantes Las banderas a encender
   * @return Flags con las banderas deseadas encendidas.
   */
  public static int encenderBanderas(int flags, int... constantes) {
    for (int constante : constantes) {
      flags = flags | constante;
    }
    return flags;
  }

  /**
   * Verifica si la bandera de "TOMBSTONE" esta encendida.
   *
   * <p>
   * Revisa el primer bit de la bandera (en este caso, TOMBSTONE) y regresa
   * verdadero o false dependiendo de si esta encendido o apagado
   * 
   * @param flags Un int que se usara como bitmask
   * @return {@code true} si se marca tombstone, de lo contrario {@code false}
   * @see #TOMBSTONE
   */
  public static boolean esTombstone(int flags) {
    return ((flags & TOMBSTONE) != 0);
  }

  /**
   * Conversion de int a short.
   *
   * @param flags Un int que se usara como bitmask
   * @return El argumento convertido a short
   */
  public static short aShort(int flags) {
    if (flags < 0 || flags > MAX_VALOR)
      throw new IllegalArgumentException("Banderas fuera de rango: " + flags);
    return (short) flags;
  }

  /**
   * Conversion de short a int
   *
   * @param valor El argumento a convertir
   * @return El argumento convertido a int (sin negativos)
   */
  public static int desdeShort(short valor) {
    return Short.toUnsignedInt(valor);
  }

}
