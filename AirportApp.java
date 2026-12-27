import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class AirportApp {
	static void displayMenu(){
		System.out.println("Q - Query the airport information by entering the airport code.");
		System.out.println("D - Find the minimum distance between two airports.");
		System.out.println("E - Exit.");
	}

	static double findDistance(String codeFrom, String codeTo){
		double distance = 0;
		return distance;
	}

	public static void main(String[] args) {
		// Dictionary structure to store the airport code with its info
		Dictionary <String, String> airportInfo = new HashedDictionary<>();
		Graph<String> airportGraph = new Digraph<>();

		try(Scanner fileSC = new Scanner(new File("airports.csv"))) {
			while(fileSC.hasNextLine()){
				String line = fileSC.nextLine();
				String[] parts = line.split(",", 2);

				String code = parts[0].trim();
				String info = parts[1].trim();

				airportInfo.put(code, info);
				airportGraph.addVertex(code);
			}
		} catch(FileNotFoundException e){
			System.err.println("File not found.");
			return;
		}

		// Graph structure to store the airport as vertices and add the edges with the weight(distance)
		try(Scanner fileSC2 = new Scanner(new File("distances.csv"))) {
			while(fileSC2.hasNextLine()){
				String line = fileSC2.nextLine();
				String[] parts = line.split(",");

				String begin = parts[0].trim();
				String end = parts[1].trim();
				double distance = Double.parseDouble(parts[2].trim());

				airportGraph.addEdge(begin, end, distance);
			}
		} catch (FileNotFoundException e){
			System.err.println("Distances file not found.");
			return;
		}

		System.out.println("Airports v0.23 by I. Garcia\n");
		Scanner sc = new Scanner(System.in);

		boolean status = true;		// this variable is to indicate when the while loop to stop
		while(status){
			displayMenu();

			System.out.print("Command? ");
			String command = sc.nextLine().toUpperCase(); // scope to get users input

			switch(command){
				case "Q":
					System.out.print("Airport code? ");
					String code = sc.nextLine().toUpperCase();
					// checks if code is found in dictionary
					String info = airportInfo.get(code);
					if(info != null){
						System.out.println(info + "\n");
					} else
						System.out.println("Airport code unknown\n");
					break;
				case "D":
					System.out.println("Airport codes from to? ");
					String[] codes = sc.nextLine().trim().toUpperCase().split("\\s+");

					if(codes.length != 2){
						System.out.println("Please enter two airport codes.");
						break;
					}
					String firstAirport = codes[0];
					String secondAirport = codes[1];
					
					if(airportInfo.get(firstAirport) == null || airportInfo.get(secondAirport) == null){
						System.out.println("Airport code unknown.");
						break;
					}

					Stack<String> route = new ArrayStack<>();
					double distance = airportGraph.dijkstra(firstAirport, secondAirport, route);

					if(Double.isInfinite(distance)){
						System.out.println("Airports not connected.");
						break;
					}
					System.out.println("The minimum distance between " + firstAirport + " and " + secondAirport +
						" is " + distance + ":");

					while(!route.isEmpty()){
						String airport = route.pop();
						System.out.println(airportInfo.get(airport) + " (" + airport + ")");
					}
					
					break;
				case "E":
					status = false;
					break;
				default:
					System.out.println("Invalid command");
					break;

			}
		}
		sc.close();
	}
}
