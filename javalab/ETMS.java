import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
class Route{
    private int routeId;
    private String driverName;
    private String vehicleNumber;
    private String startLocation;
    private String endLocation;
    public Route(int routeId, String driverName, String vehicleNumber, String startLocation,String endLocation) {
        this.routeId = routeId;
        this.driverName = driverName;
        this.vehicleNumber = vehicleNumber;
        this.startLocation = startLocation; 
        this.endLocation = endLocation;
}
public int getRouteId() {
    return routeId;
}
public String getDriverName() {
    return driverName ;
}
public String getVehicleNumber() {
    return vehicleNumber;
}
public String getStartLocation() {
    return startLocation;
}public String getEndLocation() {
    return endLocation;
}
public boolean isValidRoute() {
        return !startLocation.isEmpty() && !endLocation.isEmpty();
    }
    public String toString() {
      return  routeId + "," + driverName + "," + vehicleNumber+","+startLocation+"," +endLocation;
    } 
}
class ETMS{
    private static final String ROUTES_FILE = "routes.txt";
    private static final String EMP_ROUTES = "employees.txt";
    public static void addRoute(Route route) {
        if (route.isValidRoute()) {
            try (FileWriter fw = new FileWriter(ROUTES_FILE, true)) {
                fw.write(route.toString() + "\n");
            } catch (IOException e) {
            }
        } 
    }
   

    public static void assignEmployeeToRoute(int employeeId, int routeId) {
        try (FileWriter fw = new FileWriter(EMP_ROUTES, true)) {
            fw.write(employeeId + "," + routeId + "\n");
        } catch (IOException e) {
        }
    }
    public static void viewAllRoutes() {
        try (BufferedReader br = new BufferedReader(new FileReader(ROUTES_FILE))) {
            String i ;
            while ((i = br.readLine()) != null) {
                System.out.println(i);
            }
        } catch (IOException e) {
    }

}
public static void viewAllEmployeeRoutes() {
    try (BufferedReader br = new BufferedReader(new FileReader(EMPLOYEE_ROUTES_FILE))) {
        String line;
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }
    } catch (IOException e) {
    }
}
 public static void updateAssignedRoute(int employeeId, int newRouteId) {
        File inputFile = new File(EMP_ROUTES);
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
                System.out.println("Employee not found.");
            } else {
            }
     inputFile.delete();
            tempFile.renameTo(inputFile);
        } catch (IOException e) {
        }
    }

}

public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("1.add new route");
            System.out.println("add employee");
            System.out.println("view all routes");
            System.out.println("view employee routes");
            int choice = scanner.nextInt();
            switch(choice){
          case 1:
                System.out.println("enter route id");
                int routeId = scanner.nextInt();
                System.out.println("driver name");
                String driverName = scanner.nextLine();
                System.out.println("vehicel num");
                String vehicleNumber=scanner.nextLine();
                System.out.println("startLocation");
                String startLocation=scanner.nextLine();
                System.out.println(" endLocation");
                String endLocation=scanner.nextLine();
                Route route = new Route(routeId, driverName, vehicleNumber, startLocation, endLocation);
                addRoute(route);
                break;
                case 2:
                System.out.print("Enter Employee ID: ");
                int employeeId = scanner.nextInt();
                System.out.print("Enter Route ID: ");
                int empRouteId = scanner.nextInt();
                assignEmployeeToRoute(employeeId, empRouteId);
                break;
                case 3:
                viewAllRoutes();
                break;

            // case 4:
            //     viewAllEmployeeRoutes();
            //     break;
            }

        }
}
}