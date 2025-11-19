# Analisis del wsdl
El analisis por parte de chatgpt fue bastante bueno, ya que me resumio todas las operaciones presentes en el WSDL,
incluyento tanto los request,response y tipos, además de los posibles objetos que puedo crear en Java para
mapear esos servicios.

Aqui mi correción de esta respuesta seria cambiar el uso de clases por Record con la finalidad de
tener mas limpias mi clases y asegurar la inmutabilidad de los objetos cuando viajan entre las difernetes capas de 
la aplicación.



# Analisis generación archivo openapi.yaml

El prompt que se le dio a chatgpt fue bien claro, ello permitio que la  ai genere todos los paths, parametros,schemas y nomenclaturas
de los objetos en base al wsdl que se le compatio. Para este escenario no fue necesario realizar algun ajuste a nivel de estructura.
