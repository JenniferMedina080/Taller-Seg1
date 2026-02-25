package ui;

import java.util.Scanner;
import model.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SmartHome home = new SmartHome();

        int option;

        do {

            System.out.println("\n====== SMART HOME SYSTEM ======");
            System.out.println("1. Add Smart Light");
            System.out.println("2. Add Thermostat");
            System.out.println("3. Add Security Camera");
            System.out.println("4. Turn ON device");
            System.out.println("5. Turn OFF device");
            System.out.println("6. Configure device");
            System.out.println("7. Start camera recording");
            System.out.println("8. Stop camera recording");
            System.out.println("9. Find device by ID");
            System.out.println("10. Show all devices");
            System.out.println("0. Exit");

            option = sc.nextInt();
            sc.nextLine();

            try {

                switch (option) {

                    // ADD LIGHT
                    case 1:

                        System.out.println("Enter device ID:");
                        String idLight = sc.nextLine();

                        System.out.println("Enter device name:");
                        String nameLight = sc.nextLine();

                        SmartLight light =
                                new SmartLight(idLight, nameLight);

                        home.addDevice(light);

                        System.out.println("Smart Light added.");
                        break;


                    // ADD THERMOSTAT
                    case 2:

                        System.out.println("Enter device ID:");
                        String idThermo = sc.nextLine();

                        System.out.println("Enter device name:");
                        String nameThermo = sc.nextLine();

                        SmartThermostat thermostat =
                                new SmartThermostat(idThermo, nameThermo);

                        home.addDevice(thermostat);

                        System.out.println("Thermostat added.");
                        break;


                    // ADD CAMERA
                    case 3:

                        System.out.println("Enter device ID:");
                        String idCamera = sc.nextLine();

                        System.out.println("Enter device name:");
                        String nameCamera = sc.nextLine();

                        SecurityCamera camera =
                                new SecurityCamera(idCamera, nameCamera);

                        home.addDevice(camera);

                        System.out.println("Camera added.");
                        break;


                    // TURN ON DEVICE
                    case 4:

                        System.out.println("Enter device ID:");
                        String idOn = sc.nextLine();

                        home.turnOnDevice(idOn);

                        System.out.println("Device turned ON.");

                        break;


                    // TURN OFF DEVICE
                    case 5:

                        System.out.println("Enter device ID:");
                        String idOff = sc.nextLine();

                        home.turnOffDevice(idOff);

                        System.out.println("Device turned OFF.");

                        break;


                    // CONFIGURE DEVICE
                    case 6:

                        System.out.println("Enter device ID:");
                        String idConfig = sc.nextLine();

                        Device d =
                                home.findDeviceById(idConfig);

                        if (d instanceof Configurable) {

                            System.out.println("Enter value:");
                            double value = sc.nextDouble();
                            sc.nextLine();

                            Configurable c =
                                    (Configurable) d;

                            c.configure(value);

                            System.out.println("Device configured.");

                        } else {

                            System.out.println(
                                    "Device is not configurable");

                        }

                        break;


                    // START RECORDING
                    case 7:
                        System.out.println("Enter camera ID:");
                        String idRec = sc.nextLine();

                        Device dRec =
                                home.findDeviceById(idRec);

                        if (dRec instanceof SecurityCamera) {

                            SecurityCamera cam =
                                    (SecurityCamera) dRec;

                            cam.startRecording();

                            System.out.println("Recording started.");

                        } else {

                            System.out.println(
                                    "Device is not a camera");

                        }

                        break;


                    // STOP RECORDING
                    case 8:

                        System.out.println("Enter camera ID:");
                        String idStop = sc.nextLine();

                        Device dStop =
                                home.findDeviceById(idStop);

                        if (dStop instanceof SecurityCamera) {

                            SecurityCamera cam2 =
                                    (SecurityCamera) dStop;

                            cam2.stopRecording();

                            System.out.println("Recording stopped.");

                        } else {

                            System.out.println(
                                    "Device is not a camera");

                        }

                        break;


                    // FIND DEVICE
                    case 9:

                        System.out.println("Enter device ID:");
                        String idFind = sc.nextLine();

                        Device found =
                                home.findDeviceById(idFind);

                        System.out.println(found);

                        break;


                    // SHOW DEVICES
                    case 10:

                        System.out.println("\nDEVICES LIST:");

                        for (Device dev :
                                home.getAllDevices()) {

                            System.out.println(dev);

                        }

                        break;


                    case 0:

                        System.out.println("Program finished.");

                        break;


                    default:

                        System.out.println(
                                "Invalid option");

                }

            }

            catch (DeviceNotFoundException e) {

                System.out.println(e.getMessage());

            }

            catch (InvalidValueException e) {

                System.out.println(e.getMessage());

            }

            catch (Exception e) {

                System.out.println(
                        "Unexpected error: "
                                + e.getMessage());

            }

        }

        while (option != 0);

        sc.close();

    }

}