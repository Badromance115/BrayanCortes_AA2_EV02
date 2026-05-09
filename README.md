# Evidencia GA7-220501096-AA2-EV02

**Programa:** Análisis y Desarrollo de Software  
**Componente formativo:** Construcción de aplicaciones con JAVA  
**Evidencia:** GA7-220501096-AA2-EV02 módulos de software codificados y probados  
**Módulo implementado:** Gestión web de clientes con Servlets, JSP, formularios HTML, métodos GET y POST, JDBC y MySQL.

## 1. Objetivo

Codificar y probar un módulo web en Java que permita gestionar clientes mediante una aplicación web desarrollada con Servlets y JSP.

El módulo permite:

- Consultar clientes.
- Buscar clientes por ID mediante método GET.
- Insertar clientes mediante formulario HTML y método POST.
- Actualizar clientes mediante formulario HTML y método POST.
- Eliminar clientes mediante formulario HTML y método POST.

## 2. Tecnologías usadas

- Java 17.
- Maven.
- Jakarta Servlets.
- JSP.
- HTML y CSS.
- JDBC.
- MySQL.
- Git y GitHub.
- Jetty Maven Plugin para ejecución local.

## 3. Preparar la base de datos

Ejecute el archivo SQL:

```text
scripts/database.sql
```

Este script crea la base de datos `evidencia_java`, la tabla `clientes`, el usuario `java_user` y registros iniciales.

## 4. Ejecutar el proyecto

Desde la carpeta raíz del proyecto:

```bash
mvn clean package
mvn jetty:run
```

Luego abra en el navegador:

```text
http://localhost:8080/ev02/
```

## 5. Evidencias de funcionamiento sugeridas

Crear una carpeta llamada:

```text
evidencias_funcionamiento
```

Guardar capturas con estos nombres:

```text
01_inicio_web.png
02_listar_clientes_get.png
03_buscar_cliente_get.png
04_formulario_insertar_post.png
05_cliente_insertado.png
06_formulario_actualizar_post.png
07_cliente_actualizado.png
08_cliente_eliminado.png
09_build_success.png
```

## 6. Versionamiento con Git

```bash
git init
git add .
git commit -m "Evidencia AA2 EV02 modulo web con servlets y JSP"
git branch -M main
git remote add origin URL_DEL_REPOSITORIO
git push -u origin main
```

Luego pegue el enlace del repositorio en `ENLACE_REPOSITORIO.txt`.

## 7. Entrega

La carpeta comprimida debe llamarse:

```text
BrayanCortes_AA2_EV02.zip
```

Debe contener los archivos del proyecto, script SQL, archivo con enlace del repositorio, capturas de funcionamiento y README.
