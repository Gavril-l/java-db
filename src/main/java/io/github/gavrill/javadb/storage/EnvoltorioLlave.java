package io.github.gavrill.javadb.storage;

import java.util.Arrays;
import java.util.HexFormat;
import io.github.gavrill.javadb.api.Almacen;

/**
 * Clase envoltorio de arreglos de bytes para compararlos por contenido.
 */
final class EnvoltorioLlave {

  private final byte[] key;
  private final int hashCode;
  /**
   * Tamaño maximo de llave. {@value}
   */
  private final int KEY_MAX_SIZE = Almacen.KEY_MAX_SIZE;

  /**
   * Constructor de la clase.
   *
   * @param key Llave a envolver.
   * @throws IllegalArgumentException En caso de una llave nula, vacia, o mayor a
   *                                  {@value Almacen#KEY_MAX_SIZE} bytes.
   */
  EnvoltorioLlave(final byte[] key) {
    if (key == null)
      throw new IllegalArgumentException("La llave no puede ser nula");

    if (key.length == 0)
      throw new IllegalArgumentException("La llave no estar vacia");

    if (key.length > KEY_MAX_SIZE)
      throw new IllegalArgumentException(
          "El tamaño de la llave no puede ser mayor a " + KEY_MAX_SIZE + " bytes");

    this.key = key.clone();
    this.hashCode = Arrays.hashCode(this.key);
  }

  /**
   * Comparacion de llaves por valor.
   * 
   * @return {@code true} Si las llaves son iguales, de lo contrario regresa
   *         {@code false}.
   * @see java.lang.Object#equals(java.lang.Object)
   */
  @Override
  public boolean equals(Object obj) {
    if (obj == this)
      return true;

    if (obj == null)
      return false;

    if (obj.getClass() != EnvoltorioLlave.class)
      return false;

    EnvoltorioLlave objConvertido = (EnvoltorioLlave) obj;

    if (this.hashCode != objConvertido.hashCode)
      return false;

    return Arrays.equals(this.key, objConvertido.key);
  }

  /**
   * Metodo para regresar la llave.
   *
   * <p>
   * Regresa una copia de la llave para apegarse con las convenciones establecidas
   * en la api.
   *
   * @return Una copia del {@code byte[]} de la llave
   */
  byte[] getKey() {
    return key.clone();
  }

  @Override
  public int hashCode() {
    return hashCode;
  }

  @Override
  public String toString() {
    return "Tamaño de llave: " + key.length + "; Primeros bytes (30 max): "
        + HexFormat.of().formatHex(key, 0, Math.min(30, key.length));
  }

}
