package model;

import java.io.*;
import java.util.ArrayList;

public class CategoryDao {
    private ArrayList<Category> list = new ArrayList<>();

    public void loadFromFile(String fileName) {
        list.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                Category c = new Category(parts[0].trim(), parts[1].trim(), parts[2].trim());
                list.add(c);
            }
        } catch (IOException e) {
            System.out.println("Khong doc duoc file: " + e.getMessage());
        }
    }

    public void saveToFile(String fileName) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            for (Category c : list) {
                bw.write(c.getCategoryId() + "," + c.getCategoryName() + "," + c.getDescription());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Khong ghi duoc file: " + e.getMessage());
        }
    }

    public void addCategory(Category c) {
        list.add(c);
    }

    public Category searchById(String id) {
    for (Category c : list) {
        if (c.getCategoryId().equalsIgnoreCase(id)) {
            return c;
        }
    }
    return null;
}

    public Category updateById(String id) {
        for (Category c : list) {
            if (c.getCategoryId().equalsIgnoreCase(id)) 
                return c;
        }
        return null;
    }

    public boolean removeById(String id) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getCategoryId().equalsIgnoreCase(id)) {
                list.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Category> getList() {
        return list;
    }
}
