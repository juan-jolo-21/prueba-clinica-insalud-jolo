# Pasos para ejecutar script

1. crear base de datos 'insalud' en postgresql con usuario postgres y contraseña (se mantendrá en valores por defecto, modificar acorde a la situación del localhost a desplegar)
2. usando pgadmin o psql, ejecutar el archivo 'scripts.sql'
3. desplegar el servicio, este usará el puerto 7777
4. endpoints construidos
    -GET http://localhost:7777/api/atenciones para obtener todas las atenciones
    -GET http://localhost:7777/api/atenciones/{id} para obtener la atencion por id
    -POST http://localhost:7777/api/atenciones para insertar una nueva atención (es necesario que existan médico y paciente)

### Importante: hay archivos json que ejemplifican las salidas y entradas de este servicio