package ahmedsinghzhangstudyhelper;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Scanner;

public class Notes {
    
    private ArrayList<Section> sectionList;
    private int readingIndex;
    private boolean active;
    
    public Notes() {
        
    }
    
    public Notes(ArrayList<Section> parts) {
        sectionList = parts;
    }
    
    public void loadNotes(String filepath) {
        try {
            InputStream f = Quiz.class.getResourceAsStream(filepath);
            Scanner s = new Scanner(f);
            
            while (s.hasNextLine()) {
                String title = s.nextLine();
                
                String content = "";
                
                while (true) {
                    String line = s.nextLine();
                    
                    if (line.isEmpty()) {
                        break;
                    } else {
                        content += line;
                    }
                }
                
                sectionList.add(new Section(title, content));
            }
        } catch (Exception e) {
            System.err.println(e);
        }
    }
}
