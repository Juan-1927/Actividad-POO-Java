import java.util.ArrayList;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        Random random = new Random();

        // =====================================================
        // EJERCICIO 1 - PERSONAS
        // =====================================================

        System.out.println("==============================================");
        System.out.println("         EJERCICIO 1 - PERSONAS");
        System.out.println("==============================================");

        ArrayList<Persona> personas = new ArrayList<>();

        String[] nombres = {
            "Juan", "Maria", "Carlos", "Laura", "Pedro",
            "Ana", "Santiago", "Valentina", "Andres", "Camila"
        };

        // Crear 10 personas con datos aleatorios
        for (int i = 0; i < 10; i++) {

            String nombre = nombres[i];

            // Edad aleatoria entre 15 y 40
            int edad = random.nextInt(26) + 15;

            // Documento aleatorio de 9 dígitos
            String documento = String.valueOf(
                random.nextInt(900000000) + 100000000
            );

            Persona persona = new Persona(
                nombre,
                edad,
                documento
            );

            personas.add(persona);
        }

        // Mostrar información de las personas
        for (Persona persona : personas) {

            persona.mostrarInformacion();

            if (persona.esMayorDeEdad()) {
                System.out.println("Resultado: Es mayor de edad");
            } else {
                System.out.println("Resultado: No es mayor de edad");
            }

            System.out.println("----------------------------------------------");
        }


        // =====================================================
        // EJERCICIO 2 - EMPLEADOS
        // =====================================================

        System.out.println();
        System.out.println("==============================================");
        System.out.println("         EJERCICIO 2 - EMPLEADOS");
        System.out.println("==============================================");

        ArrayList<Empleado> empleados = new ArrayList<>();

        String[] nombresEmpleados = {
            "Pepito Perez",
            "Maria Lopez",
            "Carlos Gomez",
            "Laura Rodriguez",
            "Pedro Martinez",
            "Ana Torres",
            "Santiago Diaz",
            "Valentina Ruiz",
            "Andres Castro",
            "Camila Vargas"
        };

        // Crear 10 empleados aleatoriamente
        for (int i = 0; i < 10; i++) {

            String nombre = nombresEmpleados[i];

            // Elegir aleatoriamente el tipo de empleado
            int tipoEmpleado = random.nextInt(2);

            if (tipoEmpleado == 0) {

                // Empleado de tiempo completo

                long salario =
                    (random.nextInt(15) + 10) * 100000L;

                long bonificacion =
                    (random.nextInt(6) + 1) * 100000L;

                EmpleadoTiempoCompleto empleado =
                    new EmpleadoTiempoCompleto(
                        nombre,
                        salario,
                        bonificacion
                    );

                empleados.add(empleado);

            } else {

                // Empleado por horas

                int horasTrabajadas =
                    random.nextInt(21) + 20;

                long valorHora =
                    (random.nextInt(3) + 5) * 10000L;

                EmpleadoPorHoras empleado =
                    new EmpleadoPorHoras(
                        nombre,
                        horasTrabajadas,
                        valorHora
                    );

                empleados.add(empleado);
            }
        }

        // Mostrar información de los empleados
        int contador = 1;

        for (Empleado empleado : empleados) {

            System.out.println();
            System.out.println("Empleado " + contador);
            System.out.println("Nombre: " + empleado.getNombre());

            System.out.println(
                "Salario calculado: $" +
                empleado.calcularSalario()
            );

            if (empleado instanceof EmpleadoPorHoras) {

                EmpleadoPorHoras empleadoHoras =
                    (EmpleadoPorHoras) empleado;

                System.out.println(
                    "Tipo: Empleado por horas"
                );

                System.out.println(
                    "Horas trabajadas: " +
                    empleadoHoras.getHorasTrabajadas()
                );

                System.out.println(
                    "Valor por hora: $" +
                    empleadoHoras.getValorHora()
                );

            } else if (empleado instanceof EmpleadoTiempoCompleto) {

                EmpleadoTiempoCompleto empleadoCompleto =
                    (EmpleadoTiempoCompleto) empleado;

                System.out.println(
                    "Tipo: Empleado tiempo completo"
                );

                System.out.println(
                    "Bonificacion: $" +
                    empleadoCompleto.getBonificacion()
                );
            }

            System.out.println(
                "----------------------------------------------"
            );

            contador++;
        }


        // =====================================================
        // EJERCICIO 3 - CALCULADORA
        // =====================================================

        System.out.println();
        System.out.println("==============================================");
        System.out.println("         EJERCICIO 3 - CALCULADORA");
        System.out.println("==============================================");

        Calculadora calculadora = new Calculadora();

        // Generar dos números aleatorios entre 1 y 100
        double numero1 = random.nextInt(100) + 1;
        double numero2 = random.nextInt(100) + 1;

        System.out.println("Numero 1: " + numero1);
        System.out.println("Numero 2: " + numero2);

        System.out.println("----------------------------------------------");

        // Suma
        double resultado = calculadora.sumar(
            numero1,
            numero2
        );

        calculadora.mostrarResultado(
            "Suma",
            resultado
        );

        // Resta
        resultado = calculadora.restar(
            numero1,
            numero2
        );

        calculadora.mostrarResultado(
            "Resta",
            resultado
        );

        // Multiplicación
        resultado = calculadora.multiplicar(
            numero1,
            numero2
        );

        calculadora.mostrarResultado(
            "Multiplicacion",
            resultado
        );

        // División
        resultado = calculadora.dividir(
            numero1,
            numero2
        );

        calculadora.mostrarResultado(
            "Division",
            resultado
        );
    }
}