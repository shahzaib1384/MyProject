package com.mycompany.sportsmanagementsystem;


import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.ArrayList;

public class SportsManagementSystem {

    private static final String CREDENTIALS_FILE = "Credentials.txt";
    private static final String ATHLETE_FILE = "Athlete.txt";
    private static final String TEAM_FILE = "Team.txt";
    private static final String MATCH_FILE = "Match.txt";
    private Admin currentAdmin;

    public SportsManagementSystem() {
        File credentialsFile = new File(CREDENTIALS_FILE);
        File athleteFile = new File(ATHLETE_FILE);
        File teamFile = new File(TEAM_FILE);

        try {
            credentialsFile.createNewFile();
            athleteFile.createNewFile();
            teamFile.createNewFile();
            writeAdminCredentials();
        } catch (IOException e) {
            System.err.println("Error creating files: " + e.getMessage());
        }
    }

    private void writeAdminCredentials() {
        try (FileWriter writer = new FileWriter(CREDENTIALS_FILE)) {
            Admin mainAdmin = new Admin("admin", "@@aa!23");
            writer.write(mainAdmin.getUsername() + "," + mainAdmin.getPassword());
        } catch (IOException e) {
            System.err.println("Error writing admin credentials: " + e.getMessage());
        }
    }

    private void System() {
        JFrame frame = new JFrame("Sports Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(null);
        placeComponents(panel, frame);

        frame.getContentPane().add(panel);
        frame.setSize(400, 200);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void placeComponents(JPanel panel, JFrame frame) {
        JLabel titleLabel = new JLabel("Sports Management System");
        titleLabel.setBounds(100, 10, 200, 25);
        panel.add(titleLabel);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 40, 80, 25);
        panel.add(userLabel);

        JTextField userText = new JTextField(20);
        userText.setBounds(150, 40, 200, 25);
        panel.add(userText);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 70, 80, 25);
        panel.add(passwordLabel);

        JPasswordField passwordText = new JPasswordField(20);
        passwordText.setBounds(150, 70, 200, 25);
        panel.add(passwordText);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(50, 110, 300, 25);
        panel.add(loginButton);

        JButton signupButton = new JButton("Signup");
        signupButton.setBounds(50, 140, 300, 25);
        panel.add(signupButton);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String enteredUsername = userText.getText();
                char[] enteredPassword = passwordText.getPassword();

                if (checkCredentials(enteredUsername, new String(enteredPassword))) {
                    showMainMenuPanel(frame);
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid username or password. Please try again!");
                }

                userText.setText("");
                passwordText.setText("");
            }
        });

        signupButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentAdmin = new Admin();
                String enteredUsername = JOptionPane.showInputDialog(frame, "Enter Username:");
                currentAdmin.setUsername(enteredUsername);
                char[] enteredPassword = JOptionPane.showInputDialog(frame, "Enter Password:").toCharArray();
                currentAdmin.setPassword(new String(enteredPassword));
                writeAdminToFile(currentAdmin);
                JOptionPane.showMessageDialog(frame, "Registration Successful! You can now login.");
                currentAdmin = null;
                userText.setText("");
                passwordText.setText("");
            }
        });
    }

    private void writeAdminToFile(Admin admin) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(CREDENTIALS_FILE, true))) {
            writer.println("\n"+ admin.getUsername() + "," + admin.getPassword());
        } catch (IOException e) {
            System.err.println("Error writing to credentials file: " + e.getMessage());
        }
    }

    private boolean checkCredentials(String enteredUsername, String enteredPassword) {
        try (BufferedReader reader = new BufferedReader(new FileReader(CREDENTIALS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    String savedUsername = parts[0];
                    String savedPassword = parts[1];
                    if ( enteredUsername.equals(savedUsername) && enteredPassword.equals(savedPassword)) {
                        return true;
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading credentials file: " + e.getMessage());
        }
        return false;
    }

     private void showMainMenuPanel(JFrame frame) {
        frame.getContentPane().removeAll();
        frame.repaint();

        JPanel mainMenuPanel = new JPanel(null);

        JButton athleteButton = new JButton("Athlete");
        athleteButton.setBounds(50, 20, 300, 25);
        mainMenuPanel.add(athleteButton);

        JButton teamButton = new JButton("Team");
        teamButton.setBounds(50, 60, 300, 25);
        mainMenuPanel.add(teamButton);

        JButton matchButton = new JButton("Match");
        matchButton.setBounds(50, 100, 300, 25);
        mainMenuPanel.add(matchButton);

        athleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showAthleteMenuPanel(frame);
            }
        });

        teamButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showTeamMenuPanel (frame);
            }
        });

        matchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showMatchMenuPanel (frame);
            }
        });

        JButton logoutButton = new JButton("Logout");
        logoutButton.setBounds(50, 140, 300, 25);
        mainMenuPanel.add(logoutButton);

        logoutButton.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        frame.dispose(); 
        System();
    }
    });
        frame.getContentPane().add(mainMenuPanel);
        frame.revalidate();
    }
    
    private void showAthleteMenuPanel(JFrame frame) {
        JPanel athleteMenuPanel = new JPanel(null);
        placeAthleteMenuComponents(athleteMenuPanel, frame);
        frame.getContentPane().removeAll();
        frame.getContentPane().add(athleteMenuPanel);
        frame.revalidate();
        frame.repaint();
    }

    private void placeAthleteMenuComponents(JPanel panel, JFrame frame) {
 
        
        JButton addAthleteButton = new JButton("Add Athlete");
        addAthleteButton.setBounds(50, 20, 300, 25);
        panel.add(addAthleteButton);

        JButton deleteAthleteButton = new JButton("Delete Athlete");
        deleteAthleteButton.setBounds(50, 50, 300, 25);
        panel.add(deleteAthleteButton);

        JButton viewAthleteButton = new JButton("View Athlete");
        viewAthleteButton.setBounds(50, 80, 300, 25);
        panel.add(viewAthleteButton);

        JButton updateAthleteButton = new JButton("Update Athlete");
        updateAthleteButton.setBounds(50, 110, 300, 25);
        panel.add(updateAthleteButton);

        JButton quitToMainMenuButton = new JButton("Quit to Main Menu");
        quitToMainMenuButton.setBounds(50, 140, 300, 25);
        panel.add(quitToMainMenuButton);

         addAthleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addAthlete(frame);
            }
        });
        
          deleteAthleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteAthlete(frame);
            }
        });
        
        viewAthleteButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            viewAthlete(frame);
        }
    });
        
          updateAthleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateAthlete(frame);
            }
        });

        quitToMainMenuButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showMainMenuPanel(frame);
            }
        });
    }
    
    private void addAthlete(JFrame frame) {
        Athlete newAthlete = new Athlete();

        String name = JOptionPane.showInputDialog(frame, "Enter Athlete Name:");
        int age = Integer.parseInt(JOptionPane.showInputDialog(frame, "Enter Athlete Age:"));
        int playerNumber = Integer.parseInt(JOptionPane.showInputDialog(frame, "Enter Athlete Player Number:"));
        String position = JOptionPane.showInputDialog(frame, "Enter Athlete Position:");
        String game = JOptionPane.showInputDialog(frame, "Enter Athlete Game:");

        newAthlete.setName(name);
        newAthlete.setAge(age);
        newAthlete.setPlayerNumber(playerNumber);
        newAthlete.setPosition(position);
        newAthlete.setGame(game);

        writeAthleteToFile(newAthlete);


        JOptionPane.showMessageDialog(frame, "Athlete added successfully!");

        showAthleteMenuPanel(frame);
    }
    
    private void deleteAthlete(JFrame frame) {
    String nameToDelete = JOptionPane.showInputDialog(frame, "Enter Athlete Name to Delete:");

    try {
        File inputFile = new File(ATHLETE_FILE);
        File tempFile = new File("tempData.txt");

        BufferedReader reader = new BufferedReader(new FileReader(inputFile));
        BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

        String currentLine;
        boolean found = false;

        while ((currentLine = reader.readLine()) != null) {
          
            if (currentLine.contains(nameToDelete)) {
                found = true;
                continue; 
            }
            
            writer.write(currentLine + System.getProperty("line.separator"));
        }

        writer.close();
        reader.close();

        if (found) {
            boolean successfulDelete = inputFile.delete();
            boolean successfulRename = tempFile.renameTo(inputFile);

            if (!successfulDelete || !successfulRename) {
                System.err.println("Error deleting athlete or renaming file.");
            }
            JOptionPane.showMessageDialog(frame, "Athlete deleted successfully!");
        } else {
            JOptionPane.showMessageDialog(frame, "Athlete not found.");
        }
    } catch (IOException ex) {
        System.err.println("Error deleting athlete: " + ex.getMessage());
    }
}
        
    private void viewAthlete(JFrame frame) {
    String nameToView = JOptionPane.showInputDialog(frame, "Enter Athlete Name to View:");

    try (BufferedReader reader = new BufferedReader(new FileReader(ATHLETE_FILE))) {
        String currentLine;
        boolean found = false;

        while ((currentLine = reader.readLine()) != null) {
         
            if (currentLine.contains(nameToView)) {
                found = true;

                String[] parts = currentLine.split(",");
                if (parts.length == 5) {
                    String athleteName = parts[0];
                    int athleteAge = Integer.parseInt(parts[1]);
                    int athletePlayerNumber = Integer.parseInt(parts[2]);
                    String athletePosition = parts[3];
                    String athleteGame = parts[4];

                    String message = "Name: " + athleteName + "\n"
                            + "Age: " + athleteAge + "\n"
                            + "Player Number: " + athletePlayerNumber + "\n"
                            + "Position: " + athletePosition + "\n"
                            + "Game: " + athleteGame;

                    JOptionPane.showMessageDialog(frame, message, "Athlete Details", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(frame, "Athlete not found.");
        }
    } catch (IOException ex) {
        System.err.println("Error reading athlete data: " + ex.getMessage());
    }
} 

    private void updateAthlete(JFrame frame) {

        String nameToUpdate = JOptionPane.showInputDialog(frame, "Enter Athlete Name to Update:");

        try {
            File inputFile = new File(ATHLETE_FILE);
            File tempFile = new File("tempData.txt");

            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

            String currentLine;
            boolean found = false;

            while ((currentLine = reader.readLine()) != null) {

                if (currentLine.contains(nameToUpdate)) {
                    found = true;
             
                    String[] parts = currentLine.split(",");
                    String athleteAttributes = "Name: " + parts[0] + "\nAge: " + parts[1] + "\nPlayer Number: " +
                            parts[2] + "\nPosition: " + parts[3] + "\nGame: " + parts[4];

                    String attributeToUpdate = JOptionPane.showInputDialog(frame,
                            "Current Attributes:\n" + athleteAttributes + "\nEnter Attribute to Update:");

        
                    String newValue = JOptionPane.showInputDialog(frame, "Enter New Data:");

                    
                    switch (attributeToUpdate.toLowerCase()) {
                        case "name":
                            currentLine = currentLine.replace(parts[0], newValue);
                            break;
                        case "age":
                            currentLine = currentLine.replace(parts[1], newValue);
                            break;
                        case "playernumber":
                            currentLine = currentLine.replace(parts[2], newValue);
                            break;
                        case "position":
                            currentLine = currentLine.replace(parts[3], newValue);
                            break;
                        case "game":
                            currentLine = currentLine.replace(parts[4], newValue);
                            break;
                        default:
                            JOptionPane.showMessageDialog(frame, "Invalid attribute!");
                            break;
                    }
                }
                writer.write(currentLine + System.getProperty("line.separator"));
            }

            writer.close();
            reader.close();

        
            if (found) {
                boolean successfulDelete = inputFile.delete();
                boolean successfulRename = tempFile.renameTo(inputFile);
                if (!successfulDelete || !successfulRename) {
                    System.err.println("Error deleting or Error renaming file.");
                }
                JOptionPane.showMessageDialog(frame, "Athlete updated successfully!");
            } else {
                JOptionPane.showMessageDialog(frame, "Athlete not found.");
            }
        } catch (IOException ex) {
            System.err.println("Error updating athlete: " + ex.getMessage());
        }
    }

    private void writeAthleteToFile(Athlete athlete) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ATHLETE_FILE, true))) {
            writer.println(athlete.getName() + "," + athlete.getAge() + "," +
                            athlete.getPlayerNumber() + "," + athlete.getPosition() + "," +
                            athlete.getGame());
        } catch (IOException ex) {
            System.err.println("Error writing athlete data to file: " + ex.getMessage());
        }
    }
    
    private void showTeamMenuPanel(JFrame frame) {
        JPanel TeamMenuPanel = new JPanel(null);
        placeTeamMenuComponents(TeamMenuPanel, frame);
        frame.getContentPane().removeAll();
        frame.getContentPane().add( TeamMenuPanel);
        frame.revalidate();
        frame.repaint();
    }
    
    private void placeTeamMenuComponents(JPanel panel, JFrame frame) {
    JButton addTeamButton = new JButton("Add Team");
    addTeamButton.setBounds(50, 20, 300, 25);
    panel.add(addTeamButton);

    JButton deleteTeamButton = new JButton("Delete Team");
    deleteTeamButton.setBounds(50, 50, 300, 25);
    panel.add(deleteTeamButton);

    JButton viewTeamButton = new JButton("View Team");
    viewTeamButton.setBounds(50, 80, 300, 25);
    panel.add(viewTeamButton);

    JButton updateTeamButton = new JButton("Update Team");
    updateTeamButton.setBounds(50, 110, 300, 25);
    panel.add(updateTeamButton);

    JButton quitToMainMenuButton = new JButton("Quit to Main Menu");
    quitToMainMenuButton.setBounds(50, 140, 300, 25);
    panel.add(quitToMainMenuButton);

    addTeamButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
        addTeam(frame);
        }
    });

    deleteTeamButton.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        deleteTeam(frame);
    }
    });

    viewTeamButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
        viewTeam(frame);
        }
    });

    updateTeamButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
        updateTeam(frame);   
        }
    });

    quitToMainMenuButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            showMainMenuPanel(frame);
        }
    });
}
    
   private void addTeam(JFrame frame) {
    Team newTeam = new Team();

    
    String teamName = JOptionPane.showInputDialog(frame, "Enter Team Name:");
    String teamID = JOptionPane.showInputDialog(frame, "Enter Team ID:");
    
    newTeam.setTeamName(teamName);
    newTeam.setTeamID(teamID);
    
    boolean addMorePlayers = true;

    while (addMorePlayers) {
        String playerName = JOptionPane.showInputDialog(frame, "Enter Player Name:");

        
        try (BufferedReader reader = new BufferedReader(new FileReader("Athlete.txt"))) {

            String currentLine;
            boolean playerFound = false;

            while ((currentLine = reader.readLine()) != null) {
               
                if (currentLine.contains(playerName)) {
                   
                    Athlete player = createAthleteFromLine(currentLine);
                    newTeam.addPlayer(player);
                    playerFound = true;
                    break; 
                }
            }

            if (!playerFound) {
                int option = JOptionPane.showConfirmDialog(frame,
                        "Player not found! Do you want to retry?", "Retry", JOptionPane.YES_NO_OPTION);

                if (option == JOptionPane.NO_OPTION) {
                    addMorePlayers = false;                 }
            } else {
                int option = JOptionPane.showConfirmDialog(frame,
                        "Do you want to add more players?", "Add More Players", JOptionPane.YES_NO_OPTION);

                if (option == JOptionPane.NO_OPTION) {
                    addMorePlayers = false; 
                }
            }
        } catch (IOException ex) {
            System.err.println("Error reading Athlete.txt: " + ex.getMessage());
        }
    }


    writeTeamToFile(newTeam);

    JOptionPane.showMessageDialog(frame, "Team added successfully!");
    showTeamMenuPanel(frame);
}

  private void deleteTeam(JFrame frame) {
    String teamNameToDelete = JOptionPane.showInputDialog(frame, "Enter Team Name to Delete:");

    try {
        File inputFile = new File(TEAM_FILE);
        File tempFile = new File("tempData.txt");

        BufferedReader reader = new BufferedReader(new FileReader(inputFile));
        BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

        String currentLine;
        boolean found = false;

        while ((currentLine = reader.readLine()) != null) {

            if (currentLine.contains("TEAM," + teamNameToDelete)) {
                found = true;

            
                while ((currentLine = reader.readLine()) != null && !currentLine.startsWith("TEAM,")) {
                    continue;
                }

             
                if (currentLine != null) {
                    writer.write(currentLine + System.getProperty("line.separator"));
                }

                continue; 
            }

            writer.write(currentLine + System.getProperty("line.separator"));
        }

        writer.close();
        reader.close();

        if (found) {
            boolean successfulDelete = inputFile.delete();
            boolean successfulRename = tempFile.renameTo(inputFile);

            if (!successfulDelete || !successfulRename) {
                System.err.println("Error deleting team or renaming file.");
            }
            
            tempFile.delete();
            JOptionPane.showMessageDialog(frame, "Team deleted successfully!");
        } else {
            JOptionPane.showMessageDialog(frame, "Team not found.");
        }
    } catch (IOException ex) {
        System.err.println("Error deleting team: " + ex.getMessage());
    }
}

    private void viewTeam(JFrame frame) {
    String teamNameToView = JOptionPane.showInputDialog(frame, "Enter Team Name to View:");

    try (BufferedReader reader = new BufferedReader(new FileReader("Team.txt"))) {
        String currentLine;
        boolean teamFound = false;

        while ((currentLine = reader.readLine()) != null) {
            if (currentLine.contains("TEAM," + teamNameToView)) {
                teamFound = true;

                
                String[] teamParts = currentLine.split(",");
                String teamDetails = "Team Name: " + teamParts[1] + "\n";
                teamDetails += "Team ID: " + teamParts[2] + "\n";

               
                while ((currentLine = reader.readLine()) != null && !currentLine.startsWith("TEAM,")) {
                    if (currentLine.startsWith("PLAYER,")) {
                        String[] playerParts = currentLine.split(",");
                        teamDetails += "Player Name: " + playerParts[1] + "\n";
                        teamDetails += "Player Age: " + playerParts[2] + "\n";
                        teamDetails += "Player Position: " + playerParts[3] + "\n";
                        teamDetails += "Player Game: " + playerParts[4] + "\n";
                    }
                }

                JOptionPane.showMessageDialog(frame, teamDetails, "Team Details", JOptionPane.INFORMATION_MESSAGE);
                break;  
            }
        }

        if (!teamFound) {
            JOptionPane.showMessageDialog(frame, "Team not found.");
        }
    } catch (IOException ex) {
        System.err.println("Error reading Team.txt: " + ex.getMessage());
    }
}



    private void updateTeam(JFrame frame) {
    String teamNameToUpdate = JOptionPane.showInputDialog(frame, "Enter Team Name to Update:");

    try {
        File inputFile = new File("Team.txt");
        File tempFile = new File("tempTeamData.txt");

        BufferedReader reader = new BufferedReader(new FileReader(inputFile));
        BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile));

        String currentLine;
        boolean teamFound = false;

        while ((currentLine = reader.readLine()) != null) {
            if (currentLine.contains("TEAM," + teamNameToUpdate)) {
                teamFound = true;
             
                displayTeamInfo(currentLine);

              
                String elementToUpdate = JOptionPane.showInputDialog(frame, "Enter Element to Update (teamName, teamID):");

                             String newInput = JOptionPane.showInputDialog(frame, "Enter New Data:");
                currentLine = updateTeamInfo(currentLine, elementToUpdate, newInput);
            }
            writer.write(currentLine + System.getProperty("line.separator"));
        }

        writer.close();
        reader.close();


        if (teamFound) {
            boolean successfulDelete = inputFile.delete();
            boolean successfulRename = tempFile.renameTo(inputFile);
            if (!successfulDelete || !successfulRename) {
                System.err.println("Error deleting or renaming file.");
            }
          tempFile.delete();
           JOptionPane.showMessageDialog(frame, "Team updated successfully!");
        } else {
            JOptionPane.showMessageDialog(frame, "Team not found.");
        }
    } catch (IOException ex) {
        System.err.println("Error updating team: " + ex.getMessage());
    }
    }

    private String updateTeamInfo(String teamLine, String elementToUpdate, String newInput) {
    
    String[] parts = teamLine.split(",");
    if (parts.length >= 3) {
        if (elementToUpdate.equalsIgnoreCase("teamname")) {
            parts[1] = newInput;
        } else if (elementToUpdate.equalsIgnoreCase("teamID")) {
            parts[2] = newInput;
        }
        return String.join(",", parts);
    }
    return teamLine;
}

    private void displayTeamInfo(String teamLine) {
    String[] parts = teamLine.split(",");
    if (parts.length >= 3) {
        System.out.println("Team Name: " + parts[1]);
        System.out.println("Team ID: " + parts[2]);
    }
}
    private Athlete createAthleteFromLine(String line) {
        
    String[] parts = line.split(",");
    if (parts.length == 5) {
        String name = parts[0];
        int age = Integer.parseInt(parts[1]);
        int playerNumber = Integer.parseInt(parts[2]);
        String position = parts[3];
        String game = parts[4];
        return new Athlete(name, age, playerNumber, position, game);
    }
    return null; 
}

    private void writeTeamToFile(Team team) {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter("Team.txt", true))) {
        writer.write("TEAM,"+team.getTeamName() + "," + team.getTeamID());
        writer.newLine();
        for (Athlete player : team.getPlayers()) {
            writer.write("PLAYER," + player.getName() + "," + player.getAge() + "," +
                    player.getPlayerNumber() + "," + player.getPosition() + "," + player.getGame());
            writer.newLine();
        }
    } catch (IOException ex) {
        System.err.println("Error writing Team.txt: " + ex.getMessage());
    }
}

    private void showMatchMenuPanel(JFrame frame) {
    JPanel matchMenuPanel = new JPanel(null);
    placeMatchMenuComponents(matchMenuPanel, frame);
    frame.getContentPane().removeAll();
    frame.getContentPane().add(matchMenuPanel);
    frame.revalidate();
    frame.repaint();
    }
    
    private void placeMatchMenuComponents(JPanel panel, JFrame frame) {
    JButton addMatchButton = new JButton("Add Match");
    addMatchButton.setBounds((frame.getWidth() - 300) / 2, 50, 300, 25);  
    panel.add(addMatchButton);

    JButton showMatchHistoryButton = new JButton("Show Match History");
    showMatchHistoryButton.setBounds((frame.getWidth() - 300) / 2, 80, 300, 25);
    panel.add(showMatchHistoryButton);

    JButton quitToMainMenuButton = new JButton("Quit to Main Menu");
    quitToMainMenuButton.setBounds(50, 110, 300, 25);
    panel.add(quitToMainMenuButton);

    addMatchButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
        addMatch(frame);
        }
    });

     showMatchHistoryButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
        showMatchHistory(frame);
        }
    });

    quitToMainMenuButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            showMainMenuPanel(frame);
        }
    });
}
 

private void addMatch(JFrame frame) {
    
    Match newMatch = new Match();

    String matchNumber = JOptionPane.showInputDialog(frame, "Enter Match Number:");
    String matchDate = JOptionPane.showInputDialog(frame, "Enter Match Date:");
    String stadium = JOptionPane.showInputDialog(frame, "Enter Stadium:");

    newMatch.setMatchNumber(matchNumber);
    newMatch.setDate(matchDate);
    newMatch.setStadium(stadium);

    writeMatchToFile(newMatch);

    addTeamInfoToMatch(frame, newMatch, "Team 1");

    // Step 5: Add Team 2 Information
    addTeamInfoToMatch(frame, newMatch, "Team 2");

    JOptionPane.showMessageDialog(frame, "Match added successfully!");
}


private void writeMatchToFile(Match newMatch) {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(MATCH_FILE, true))) {
        writer.write("MATCH," + newMatch.getMatchNumber() + "," + newMatch.getDate() + "," +
                newMatch.getStadium());
        writer.newLine();
    } catch (IOException ex) {
        System.err.println("Error writing match data to file: " + ex.getMessage());
    }
}

private void addTeamInfoToMatch(JFrame frame, Match match, String teamNumber) {
    String teamName = JOptionPane.showInputDialog(frame, "Enter " + teamNumber + " Name:");
    

    try (BufferedReader reader = new BufferedReader(new FileReader(TEAM_FILE))) {
        String currentLine;
        boolean teamFound = false;

        while ((currentLine = reader.readLine()) != null) {
            if (currentLine.contains("TEAM," + teamName)) {
                teamFound = true;

                writeTeamInfoToMatchFile(match, currentLine, reader);

                break;
            }
        }

        if (!teamFound) {
            JOptionPane.showMessageDialog(frame, teamNumber + " not found.");
        }
    } catch (IOException ex) {
        System.err.println("Error reading team data: " + ex.getMessage());
    }
}

private void writeTeamInfoToMatchFile(Match newMatch, String teamLine, BufferedReader reader) {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(MATCH_FILE, true))) {
        writer.write(teamLine);
        writer.newLine();

        while ((teamLine = reader.readLine()) != null && !teamLine.startsWith("TEAM,")) {
            if (teamLine.startsWith("PLAYER,")) {
                writer.write(teamLine);
                writer.newLine();
            }
        }
    } catch (IOException ex) {
        System.err.println("Error writing team data to match file: " + ex.getMessage());
    }
}

    private void showMatchHistory(JFrame frame) {
    try (BufferedReader reader = new BufferedReader(new FileReader(MATCH_FILE))) {
        String line;
        StringBuilder matchHistory = new StringBuilder();

        while ((line = reader.readLine()) != null) {
            if (line.startsWith("MATCH,")) {
                String[] parts = line.split(",");
                if (parts.length >= 4) {
                    matchHistory.append("\nMatch Number: ").append(parts[1]).append("\n");
                    matchHistory.append("Date: ").append(parts[2]).append("\n");
                    matchHistory.append("\nStadium:").append(parts[3]).append("\n");
                }
            } else if (line.startsWith("TEAM,")) {
  
            } else if (line.startsWith("PLAYER,")) {
                String[] parts = line.split(",");
                if (parts.length >= 6) {
                    matchHistory.append("Player Name: ").append(parts[1]).append("\n");
                    matchHistory.append("Age: ").append(parts[2]).append("\n");
                    matchHistory.append("Player Number: ").append(parts[3]).append("\n");
                    matchHistory.append("Position: ").append(parts[4]).append("\n");
                    matchHistory.append("Game: ").append(parts[5]).append("\n");
                }
            }
        }

        JOptionPane.showMessageDialog(frame, matchHistory.toString(), "Match History", JOptionPane.INFORMATION_MESSAGE);
    } catch (IOException ex) {
        System.err.println("Error reading match history: " + ex.getMessage());
    }
}


    public static void main(String[] args) {
        SportsManagementSystem system = new SportsManagementSystem();
        system.System();
    }
}
