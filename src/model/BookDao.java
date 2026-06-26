package model;

import java.io.*;
import java.util.ArrayList;

public class BookDao {
    private ArrayList<Book> list = new ArrayList<>();

    public void loadFromFile(String fileName) {
    list.clear();
    try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
        String line;
        br.readLine(); // bỏ qua dòng header: Book ID, Category ID, Title, Author, Price, Quantity
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;
            String[] p = line.split(",");
            if (p.length < 6) {
                System.out.println("Dong du lieu khong hop le: " + line);
                continue;
            }
            Book b = new Book(p[0].trim(), p[1].trim(), p[2].trim(), p[3].trim(),
                    Double.parseDouble(p[4].trim()), Integer.parseInt(p[5].trim()));
            list.add(b);
        }
    } catch (IOException e) {
        System.out.println("Khong doc duoc file: " + e.getMessage());
    }
}

    public void saveToFile(String fileName) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            for (Book b : list) {
                bw.write(b.getBookId() + "," + b.getCategoryId() + "," + b.getTitle() + "," +
                        b.getAuthor() + "," + b.getPrice() + "," + b.getQuantity());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Khong ghi duoc file: " + e.getMessage());
        }
    }

    // thêm sách
    public void addBook(Book b) {
        list.add(b);
    }

    // tìm sách theo id
    public Book searchById(String id) {
    for (Book b : list) {
        if (b.getBookId().equalsIgnoreCase(id)) {
            return b;
        }
    }
    return null;
}

    // update sách bằng id
    public Book updateById(String id) {
        for (Book b : list) {
            if (b.getBookId().equalsIgnoreCase(id)) return b;
        }
        return null;
    }

    // xóa id sách
    public boolean removeById(String id) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getBookId().equalsIgnoreCase(id)) {
                list.remove(i);
                return true;
            }
        }
        return false;
    }

    // tìm sách bằng tiêu đề
    public ArrayList<Book> searchByTitle(String title) {
        ArrayList<Book> result = new ArrayList<>();
        for (Book b : list) {
            if (b.getTitle().toLowerCase().contains(title.toLowerCase())) result.add(b);
        }
        return result;
    }

    // danh sách hiển thị bởi thể loại sách
    public ArrayList<Book> listByCategory(String categoryId) {
        ArrayList<Book> result = new ArrayList<>();
        for (Book b : list) {
            if (b.getCategoryId().equalsIgnoreCase(categoryId)) result.add(b);
        }
        return result;
    }

    // số lượng ít
    public ArrayList<Book> listLessQuantity(double quantity) {
        ArrayList<Book> result = new ArrayList<>();
        for (Book b : list) {
            if (b.getQuantity() < quantity) result.add(b);
        }
        return result;
    }

    // lấy list
    public ArrayList<Book> getList() {
        return list;
    }
}
