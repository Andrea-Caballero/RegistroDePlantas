#!/bin/sh
until nc -z -v -w30 db 3306
do
  echo "Esperando a que MySQL arranque..."
  sleep 2
done
echo "MySQL está listo. Iniciando app..."
exec java -jar app.jar

      