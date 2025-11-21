# Validacion humana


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



# Analisis generación de interfaces a partir openapi.yaml

La respuesta que nos dia la ai nos dios un punto de partida para configurar tanto el plugin para generar
la clases como las depedencias necesarias que se debian agregar.

Se realizo varios ajustes en el plugin `openapi-generator-maven-plugin` , se modifico el paquete base de la salida
de las clases generadas, ademas se agregaron las siguiente propiedades:

`<useJakartaEe>true</useJakartaEe>
<interfaceOnly>true</interfaceOnly>
<openApiNullable>false</openApiNullable>
<nullableReferences>false</nullableReferences>`

con la finalidad de ajustar la compatibilidad de la clases generadas con jakarta y java 17.


# Ajustes en el archivo payment-order.yaml

Si bien la ai nos refactorizo el schema PaymentOrderInitiationRequest, hicimos un ajuste adicional
al que nos  refactorizo, agregar la propiedad   minLength: 1 a todas las propiedades que son
de tipo String para asegurarnos que no venga vacias aunque ya valida que no sea null pero permitia
cadenas vacias.

Asi mismo para el monto se agrego las propiedades: minimum: 0 y exclusiveMinimum: true para que no
permite el valor de 0

# Ajustes para el prompt Junit Test

Se realizaron ajuste en la forma como se crean e injectan los mocks a la clase de test,
se agrego la anotacion @ExtendWith(MockitoExtension.class) sobre las clases.

se quito la forma como se inicilizan los mocks, por ejempplo:
`@BeforeEach
void setup() {
repository = mock(PaymentOrderRepositoryPort.class);
useCase = new GetPaymentOrderUseCase(repository);
}`

se cambio por las anotaciones @Mock y @InjectMocks, se hizo ajustes en la sintaxis para java 17.

Se agreggo en cada test la verificacion del llamado al metodo que se hace mock para asegurar que se
esta llamando al metodo,

# Generación de pruebas de integracion
La ai me proporciono una base para mis pruebas de integracion, sin embargo se hizo ajustes en ciertos aspectos, como:
 en la configuracion para iniciar el servicio de testContainer, se simplifico la creacion del datasource reduciendo codigo extra.
aprovechando que springBott >3.1.

Se agregaron varias casos de unos para validar la excepciones NotFounException y Error de campos obligatorios
de nuestros controladores. Se agrego mas asserEqual en cada prueba para calida

# Generar Dockerfile y docker-compose

Se realizo un ajuste en el puerto que se mapea mysql, se cambio 3306 a 3307, debido a que en mi local ya tengo un
contenedor en ese puerto, se ajusto la url de conexion del microservio.

Ademas se realizo una validacion de las dependencias descargadas para comprobar si no son muy pesadas.

No fue necesario realizar mas cambios.
