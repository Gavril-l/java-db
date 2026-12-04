package io.github.gavrill.javadb.api;

import java.io.IOException;
import java.util.Optional;

/**
 * Almacen persistende de pares "llave - valor" basado en bitcask.
 * 
 * <p>
 * No segura para uso en multiples hilos.
 * 
 */
public interface Almacen extends AutoCloseable {

  /**
   * El tamaño maximo de una llave. {@value}
   */
  static final String KEY_MAX_SIZE = "65,535";

  /**
   * Almacena un par "llave - valor".
   *
   * <p>
   * Consideraciones:
   *
   * <ul>
   * <li>Se limita el tamaño de la llave entre 1 y {@value #KEY_MAX_SIZE} (un
   * uint16).
   * <li>Se limita el tamaño del valor entre 1 byte y 64 MiB.
   * <li>No se permite una llave o valor vacios.
   * <li>El uso con una llave existente sobreescribe el valor guardado.
   * <li>Modificar el arreglo despues de llamar a put no cambia lo almacenado.
   * </ul>
   * 
   * @param key   El valor en {@code byte[]} con el que se accesara al dato
   *              guardado
   * @param value El valor en {@code byte[]} del dato a guardar
   * @throws IOException              Si falla la escritura.
   * @throws IllegalArgumentException Si la llave o valor es {@code null} o
   *                                  incumplen con las consideraciones.
   * @throws IllegalStateException    Si el objeto ya esta cerrado.
   */
  void put(byte[] key, byte[] value) throws IOException, IllegalArgumentException, IllegalStateException;

  /**
   * Busca y devuelve un dato guardado en base a llave proporcionada.
   * 
   * <p>
   * Consideraciones:
   *
   * <ul>
   * <li>Se limita el tamaño de la llave entre 1 y {@value #KEY_MAX_SIZE} (un
   * uint16).
   * <li>No se permiten llaves vacias.
   * <li>El arreglo devuelto es independiente del almacenado.
   * </ul>
   * 
   * @param key El valor en bytes que sirve para buscar el dato guardado
   * @return En caso de encontrar el objeto, devuelve el valor asociado, de no
   *         encontrarlo, un {@code Optional} vacio.
   * @throws IOException              Si falla la lectura.
   * @throws IllegalArgumentException Si la llave es {@code null} o incumple con
   *                                  las consideraciones.
   * @throws IllegalStateException    Si el objeto ya esta cerrado.
   */
  Optional<byte[]> get(byte[] key) throws IOException, IllegalArgumentException, IllegalStateException;

  /**
   * Busca y elimina un dato guardado en base a la llave proporcionada.
   * 
   * <p>
   * Consideraciones:
   *
   * <ul>
   * <li>Se limita el tamaño de la llave entre 1 y {@value #KEY_MAX_SIZE} (un
   * uint16).
   * <li>No se permiten llaves vacias.
   * </ul>
   *
   * @param key El valor en bytes que sirve para buscar el dato guardado
   * @return Regresa {@code true} si el objeto se encontro y fue eliminado, de
   *         otra manera regresara {@code false}
   * @throws IOException              Si falla la escritura.
   * @throws IllegalArgumentException Si la llave es {@code null} o incumple con
   *                                  las consideraciones.
   * @throws IllegalStateException    Si el objeto ya esta cerrado.
   */
  boolean delete(byte[] key) throws IOException, IllegalArgumentException, IllegalStateException;

  /**
   * Cierra el almacen y libera recursos que utiliza.
   * 
   * <p>
   * Es seguro llamar a este método más de una vez; las llamadas posteriores a
   * la primera no tienen efecto. Después de cerrarlo, cualquier otra operación
   * lanza {@link IllegalStateException}.
   * 
   * @throws IOException Si ocurre un error al liberar los recursos.
   * @see java.lang.AutoCloseable#close()
   */
  @Override
  void close() throws IOException;
}
