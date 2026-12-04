# Formato de registro

## Estructura de datos

| Campo | Tamaño | Notas |
| --- | --- | --- |
| CRC32 | 4 bytes | Cubre los campos siguientes |
| Flags | 2 bytes | Bit 0 = tombstone, resto sin decidir |
| Longitud de llave | 2 bytes | 1 a 65 535 |
| Longitud de valor | 4 bytes | 0 en tombstone; en put, entre 1 y limite de API |
| Llave | N bytes | |
| Valor | M bytes | Vacio en un tombstone |


