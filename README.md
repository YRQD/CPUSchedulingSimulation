## Running the Application

1. Open the project in IntelliJ IDEA
2. Run `Main.java`
3. Use the GUI to add processes and simulate scheduling algorithms

## Requirements

- IntelliJ IDEA (recommended for GUI form editing)
- Java JDK 8 or higher

## Project Structure

```
|
│   └── Algorithms.java   # Scheduling algorithm implementations
│   ├── Process.java      # Process data model
│   ├── Display.form      # IntelliJ GUI form for display window
│   ├── Display.java      # Results display window
│   ├── GUI.form          # IntelliJ GUI form for main window
│   ├── GUI.java          # Main input GUI window
│   ├── Main.java         # Application entry point
├── src/
```

## How It Works

1. Add processes by entering:
   - Process number (n)
   - Burst time
   - Priority
2. Set the time quantum for Round Robin scheduling
3. Click "Start" to run all scheduling algorithms
4. View the results showing:
   - Average turnaround time
   - Average waiting time
   - Turnaround time for each process
   - Waiting time for each process
   - Process states at each time step

## Features

- **Round Robin (RR)** - Processes are executed in a circular manner with a configurable time quantum
- **Priority Scheduling** - Processes are executed based on their priority (lower number = higher priority)
- **SJF (Shortest Job First)** - Processes with the shortest burst time are executed first
- **FCFS (First Come First Served)** - Processes are executed in the order they arrive


A Java Swing application that simulates and visualizes various CPU scheduling algorithms used in operating systems. 