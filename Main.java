public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        // Creación de equipos
        ArrayList<Equipo> Equipos = new ArrayList<>();
        Equipo halcones = new Equipo("Halcones", "Trebukyo University", 3, 7);
        Equipo gatos = new Equipo("Gatos", "Tosakyo University", 2, 7);
        Equipo cuervos = new Equipo("Cuervos", "Hoksaka University", 1, 7);

        Equipos.add(halcones);
        Equipos.add(gatos);
        Equipos.add(cuervos);

        // Almacenamiento de integrantes de los equipos
        ArrayList<Integrante> jugHalcones = new ArrayList<>();
        ArrayList<Integrante> jugGatos = new ArrayList<>();
        ArrayList<Integrante> jugCuervos = new ArrayList<>();
        ArrayList<Integrante> Usuarios = new ArrayList<>();

        // Creación de integrantes del equipo Halcones
        Entrenador entrenadorHalc = new Entrenador("Ryan", 111, 33333333, "50 metros norte de la iglesia central", "Entrenador", "111", 7000, "Entrenador certificado de comité de voleibol brasileño", "Entrenador y jugador profesional del equipo nacional de Brasil", 111);
        Jugador jugador1H = new Jugador("Bokuto", 125, 23452345, "Residencias de Trebukyo University", "Jugador de Halcones", "Boku", "Opuesto", 3, "Si");
        Jugador jugador2H = new Jugador("Kirey", 464, 67896789, "Residencias de Trebukyo University", "Jugador de Halcones", "K1ri3", "Colocador", 7, "Si");
        Jugador jugador3H = new Jugador("Romonov", 548, 12561256, "Residencias de Trebukyo University", "Jugador de Halcones", "rrr", "Centro", 4, "Si");

        jugHalcones.add(entrenadorHalc);
        jugHalcones.add(jugador1H);
        jugHalcones.add(jugador2H);
        jugHalcones.add(jugador3H);
        Usuarios.add(entrenadorHalc);
        Usuarios.add(jugador1H);
        Usuarios.add(jugador2H);
        Usuarios.add(jugador3H);

        // Creación de integrantes del equipo Gatos
        Entrenador entrenadorGat = new Entrenador("Kuroo", 222, 22222222, "300 metros oeste del Uniqlo", "Entrenador", "222", 15000, "Certificaciones como entrenador de voleibol", "Exjugador del equipo nacional de Italia de voleibol", 222);
        Jugador jugador1G = new Jugador("Alexander", 463, 78327832, "Residencias de Tosakyo University", "Jugador de jugGatos", "Ita", "Libero", 8, "Si");
        Jugador jugador2G = new Jugador("Giulio", 823, 13712745, "Residencias de Tosakyo University", "Jugador de jugGatos", "Milan", "Colocador", 15, "Si");
        Jugador jugador3G = new Jugador("Ares", 132, 67673232, "Residencias de Tosakyo University", "Jugador de jugGatos", "Roma", "Wing Spiker", 2, "No");

        jugGatos.add(entrenadorGat);
        jugGatos.add(jugador1G);
        jugGatos.add(jugador2G);
        jugGatos.add(jugador3G);
        Usuarios.add(entrenadorGat);
        Usuarios.add(jugador1G);
        Usuarios.add(jugador2G);
        Usuarios.add(jugador3G);

        // Creación de integrantes del equipo Cuervos
        Entrenador entrenadorCuervos = new Entrenador("Kageyama", 333, 44444444, "100 metros sur de Hoksaka University", "Entrenador", "333", 250000, "Maestria en ciencias del movimiento humano de Amstyoto University", "Exjugador profesional del equipo nacional de Japón", 171);
        Jugador jugador1C = new Jugador("Tanjiro", 648, 78782525, "Residencias de Hoksaka University", "Jugador de jugCuervos", "Akiyama", "Opuesto", 4, "Si");
        Jugador jugador2C = new Jugador("Sakusa", 178, 78781111, "Residencias de Hoksaka University", "Jugador de jugCuervos", "Retsu", "Colocador", 1, "Si");
        Jugador jugador3C = new Jugador("Osamu", 238, 64647272, "Residencias de Hoksaka University", "Jugador de jugCuervos", "Geralt", "Libero", 2, "Si");

        jugCuervos.add(entrenadorCuervos);
        jugCuervos.add(jugador1C);
        jugCuervos.add(jugador2C);
        jugCuervos.add(jugador3C);
        Usuarios.add(entrenadorCuervos);
        Usuarios.add(jugador1C);
        Usuarios.add(jugador2C);
        Usuarios.add(jugador3C);

        // Creación lista partidos.
        ArrayList<Partido> listaPartidos = new ArrayList<>();

        // Inicio del menpu con el sistema de inicio de sesión del Usuario
        Integrante integranteLog = null;
        int opcion;

        while (integranteLog == null) {
                System.out.println(" Bienvenido al sistema de gestión de equipos de voleibol" +
                        "\n Inicie sesión con sus credenciales por favor: ");
                integranteLog = entrenadorCuervos.login(Usuarios);
                if (integranteLog != null) {
                        System.out.println("Bienvenido nuevamente " + integranteLog.getNombre());
                } else {
                        System.out.println("El usuario no existe, acceso denegado. ");
                        return;
                }
        }
        do { // Menú general del usuario.
                System.out.println("Buen día, bienvenido al menú de gestión de equipos de voleibol. ");
                System.out.println("Por favor, ingrese un dígito: ");
                System.out.println("1. Ingrese al menú de entrenadores ");
                System.out.println("2. Ingrese al menú de jugadores ");
                System.out.println("3. Salir del menú. ");

                opcion = scan.nextInt();
                scan.nextLine();

                switch (opcion) {
                        case 1 -> { // Menú de los entrenadores.
                                if (!integranteLog.getPuesto().equalsIgnoreCase("Entrenador")) {
                                        System.out.println("Solo entrenadores pueden acceder a este menú. ");
                                } else {
                                        int opcionEntre = 0;
                                        do {
                                                System.out.println("Buen día, bienvenido al menú de administradores. ");
                                                System.out.println("Por favor, ingrese un dígito: ");
                                                System.out.println("1. Ver equipos. ");
                                                System.out.println("2. Ver jugadores. ");
                                                System.out.println("3. Añadir partidos. ");
                                                System.out.println("4. Ver partidos. ");
                                                System.out.println("5. Salir del menú de entrenadores. ");
                                                opcionEntre = scan.nextInt();
                                                scan.nextLine();
                                                switch (opcionEntre) {
                                                        case 1 -> { // Observar los equipos.
                                                               System.out.println(halcones + "\n");
                                                               System.out.println(gatos + "\n");
                                                               System.out.println(cuervos + "\n");
                                                                }
                                                        case 2 -> { // Observar los jugadores.
                                                               System.out.println(jugHalcones + "\n");
                                                               System.out.println(jugGatos + "\n");
                                                               System.out.println(jugCuervos + "\n");
                                                                }
                                                        case 3 -> { // Creación de un nuevo partido.
                                                                System.out.println("Registre la fecha del partido. ");
                                                                LocalDate fecha = LocalDate.parse(scan.nextLine());
                                                                System.out.println("Registre la localidad del partido. ");
                                                                String localidad = scan.nextLine();
                                                                System.out.println("Registre el equipo casa en el partido. ");
                                                                String casa = scan.nextLine();
                                                                System.out.println("Registre el equipo visitantes en el partido. ");
                                                                String retadores = scan.nextLine();
                                                                System.out.println("Registre si el partido es clasificatorio o amistoso. ");
                                                                String tipoPartido = scan.nextLine();
                                                                Partido.insertarPartido(listaPartidos, Equipos, fecha, localidad, casa, retadores, tipoPartido);
                                                        }
                                                        case 4 -> { // Observar la lista de partidos actuales.
                                                                System.out.println(listaPartidos);
                                                        }
                                                        case 5 -> {
                                                                System.out.println("Ha salido del menú de administrador.");
                                                        }
                                                }
                                        } while (opcionEntre != 5);
                                }
                        }
                        case 2 -> {
                                int opcionJug = 0;
                                do {
                                        System.out.println("Buen día, bienvenido al menú de jugadores. ");
                                        System.out.println("Por favor, ingrese un dígito: ");
                                        System.out.println("1. Ver equipos. ");
                                        System.out.println("2. Ver jugadores. ");
                                        System.out.println("3. Ver partidos. ");
                                        System.out.println("4. Salir del menú de jugadores. ");
                                        opcionJug = scan.nextInt();
                                        scan.nextLine();
                                        switch (opcionJug) {
                                                case 1 -> { // Observar los equipos actuales
                                                        System.out.println(Equipos + "\n");
                                                }
                                                case 2 -> { // Observar los jugadores por equipos.
                                                        System.out.println(jugHalcones + "\n");
                                                        System.out.println(jugGatos + "\n");
                                                        System.out.println(jugCuervos + "\n");
                                                }
                                                case 3 -> { // Observar la lista de partidos actuales.
                                                        System.out.println(listaPartidos + "\n");
                                                }
                                                case 4 -> {
                                                        System.out.println("Ha salido del menú de jugador.");
                                                }
                                        }
                                } while (opcionJug != 4);
                        }
                        case 3 -> {
                                System.out.println("Ha salido del sistema.");
                                break;
                        }
                        default -> System.out.println("Por favor elija una opción de las anteriormente mostradas.");
                }
        }while (opcion != 3);

}
