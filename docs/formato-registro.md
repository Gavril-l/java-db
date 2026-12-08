# Formato de registro

## Estructura de datos

| Campo | Offset | Tamaño | Notas |
| --- | --- | --- | --- |
| CRC32 | 0 | 4 bytes | Cubre los campos siguientes |
| Flags | 4 | 2 bytes | Bit 0 = tombstone, resto sin decidir |
| Longitud de llave | 6 | 2 bytes | 1 a 65 535 |
| Longitud de valor | 8 | 4 bytes | 0 en tombstone; en put, entre 1 y limite de API |
| Llave | 12 | N bytes | |
| Valor | 12 + N| M bytes | Vacio en un tombstone |


## BitMask

| Bit | Mascara (binario) | Valor | Significado |
| --- | --- | --- | --- |
| 0 | 0000 0000 0000 0001 | 1 | Tombstone |
| 1 a 15 | | | Reservados (deben ser 0) |


