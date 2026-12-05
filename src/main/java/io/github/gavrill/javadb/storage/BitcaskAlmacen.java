package io.github.gavrill.javadb.storage;

import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.util.Optional;

import io.github.gavrill.javadb.api.Almacen;
import java.nio.file.StandardOpenOption;
import java.util.zip.CRC32;

/**
 * BitcaskAlmacen
 */
public class BitcaskAlmacen implements Almacen {

  private final FileChannel fc;

  public BitcaskAlmacen(String fileName) throws IOException {
    this.fc = FileChannel.open(Path.of(fileName), StandardOpenOption.READ, StandardOpenOption.WRITE,
        StandardOpenOption.CREATE);
  }

  @Override
  public void put(byte[] key, byte[] value) throws IOException, IllegalArgumentException, IllegalStateException {

  }

  @Override
  public Optional<byte[]> get(byte[] key) throws IOException, IllegalArgumentException, IllegalStateException {
    // TODO Auto-generated method stub
    return Optional.empty();
  }

  @Override
  public boolean delete(byte[] key) throws IOException, IllegalArgumentException, IllegalStateException {
    // TODO Auto-generated method stub
    return false;
  }

  @Override
  public void close() throws IOException {
    // TODO Auto-generated method stub

  }

  private long getCRC32CheckSum(byte[] bytes) {
    CRC32 crc32 = new CRC32();
    crc32.update(bytes, 0, bytes.length);
    return crc32.getValue();
  }

}
