import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
class Route {
    private int routeId;
    private String driverName;
    private String vehicleNumber;
    private String startLocation;
    private String endLocation;
    public Route(int routeId, String driverName, String vehicleNumber, String startLocation, String endLocation) {
        this.routeId = routeId;
        this.driverName = driverName;
        this.vehicleNumber = vehicleNumber;
        this.startLocation = startLocation;
        this.endLocation = endLocation;
    }
    public int getRouteId() {
        return routeId;
    }
    public boolean isValidRoute() {
        return !startLocation.isEmpty() && !endLocation.isEmpty();
    }
    public String toString() {
return routeId + "," + driverName + "," + vehicleNumber + "," + startLocation + "," + endLocation;
    }
}
class ETMS2 {
    private static final String root = "routes.txt";
    private static final String EMPL_ROUTE = "employees.txt";
    public static void addRoute(Route route) {
        if (route.isValidRoute()) {
            try (FileWriter fw = new FileWriter(root, true)) {
                fw.write(route.toString() + "\n");
            } catch (IOException e) {
            }
        } else {
        }
    }
    public static void assignEmployeeToRoute(int employeeId, int routeId) {
        try (FileWriter fw = new FileWriter(EMPL_ROUTE, true)) {
            fw.write(employeeId + "," + routeId + "\n");
        } catch (IOException e) {
        }
    }
    public static void viewAllRoutes() {
        try (BufferedReader br = new BufferedReader(new FileReader(root))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
        }
    }
    public static void viewEmployeeRoutes() {
        try (BufferedReader br = new BufferedReader(new FileReader(EMPL_ROUTE))) {
            String line;
            while ((line = br.readLine()) != null) {
            System.out.println(line);
            }
        } catch (IOException e){
            System.out.println("found exception");
        }
    }
    public static void updateAssignedRoute(int employeeId, int newRouteId) {
        File inputFile = new File(EMPL_ROUTE);
        File tempFile = new File("temp.txt");
        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
             FileWriter fw = new FileWriter(tempFile)) {
            String line;
            boolean found = false;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (Integer.parseInt(data[0]) == employeeId) {
                    fw.write(employeeId + "," + newRouteId + "\n");
                    found = true;
                } else {
                    fw.write(line + "\n");
                }
            }

            if (!found) {
            } else {
            }

            inputFile.delete();
            tempFile.renameTo(inputFile);
        } catch (IOException e) {
            System.out.println("file not found");
        }
    }
    public static void deleteEmployeeRoute(int employeeId) {
        File inputFile = new File(EMPL_ROUTE);
        File tempFile = new File("temp.txt");

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
             FileWriter fw = new FileWriter(tempFile)) {

            String line;
            boolean found = false;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (Integer.parseInt(data[0]) == employeeId) {
                    found = true;
                } else {
                    fw.write(line + "\n");
                }
            }

            if (!found) { 
                System.out.println("No employee found");          
            } else {

            }
            inputFile.delete();
            tempFile.renameTo(inputFile);
        } catch (IOException e) {
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("1.Add Route");
            System.out.println("2.Assign Employee to Route");
            System.out.println("3View All Routes");
            System.out.println("4View All Employee Routes");
            System.out.println("5Update Assign Route");
            System.out.println("6Delete Employee Route");
            System.out.println("ext");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print(" Rote ID: ");
                    int routeId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print(" Driver Name: ");
                    String driverName = scanner.nextLine();
                    System.out.print(" Vehicle Num: ");
                    String vehicleNumber = scanner.nextLine();
                    System.out.print(" Start : ");
                    String startLocation = scanner.nextLine();
                    System.out.print(" End  ");
                    String endLocation = scanner.nextLine();

                    Route route = new Route(routeId, driverName, vehicleNumber, startLocation, endLocation);
                    addRoute(route);
                    break;

                case 2:
                    System.out.print(" Employee ID: ");
                    int employeeId = scanner.nextInt();
                    System.out.print(" Route ID: ");
                    int empRouteId = scanner.nextInt();
                    assignEmployeeToRoute(employeeId, empRouteId);
                    break;
                case 3:
                    viewAllRoutes();
                    break;
                case 4:
                    viewEmployeeRoutes();
                    break;
                case 5:
                    System.out.print(" Employee  update ");
                    int empIdToUpdate = scanner.nextInt();
                    System.out.print(" New Route ID: ");
                    int newRouteId = scanner.nextInt();
                    updateAssignedRoute(empIdToUpdate, newRouteId);
                    break;
                case 6:
                    System.out.print(" ID delete route: ");
                    int empIdToDelete = scanner.nextInt();
                    deleteEmployeeRoute(empIdToDelete);
                    break;
                case 7:
                    scanner.close();
                    return;
                default:
            }
        }
    }
}
