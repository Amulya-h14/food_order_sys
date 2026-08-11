package food_order_system;

import java.sql.*;

public class FoodDao {
    Connection con=DBConnection.getConnection();
    public void addFood(Food food){
        try{
            String sql="INSERT INTO food VALUES(?,?,?,?)";
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setInt(1,food.id);
            ps.setString(2,food.name);
            ps.setString(3,food.category);
            ps.setDouble(4,food.price);
            ps.executeUpdate();
            System.out.println();

        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    public void show(){

        try{
        Statement st=con.createStatement();
        ResultSet rs=st.executeQuery("SELECT * FROM food");
        System.out.println("---------------------");
        System.out.println("ID\t NAME\t CATEGORY \t PRICE");
        while(rs.next()) {
            System.out.println(
                    rs.getInt("id") + " \t" +
                            rs.getString("name") + " \t" +
                            rs.getString("category") + " \t" +
                            rs.getDouble("price"));
            }
        }
        catch (Exception e){
            e.printStackTrace();

        }
    }
    public  void searchFood(int id){
        try{
            PreparedStatement ps=con.prepareStatement("SELECT * FROM food WHERE id=?");
            ps.setInt(1,id);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                System.out.println("ID: "+rs.getInt("id"));
                System.out.println("NAME: "+rs.getString("name"));
                System.out.println("CATEGORY: "+rs.getString("category"));
                System.out.println("PRICE: "+rs.getDouble("price"));
            }else{
                System.out.println("not found");
            }
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    public void updatefood(int id,double price){
        try{
            PreparedStatement ps=con.prepareStatement("UPDATE FOOD SET price=? WHERE id=?");
            ps.setDouble(1,price);
            ps.setInt(2,id);
            int row=ps.executeUpdate();
            if(row>0){
                System.out.println("price updated");
            }else{
                System.out.println("food not  found");
            }

        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
    public void deleteFood(int id){
        try{
            PreparedStatement ps= con.prepareStatement("DELETE  food WHERE ID=?");
            ps.setInt(1,id);
            int row=ps.executeUpdate();
            if(row>0){
                System.out.println("Deleted sucessful");
            }else{
                System.out.println("food not found");
            }

        }catch(Exception e){
            throw new RuntimeException(e);
        }
    }


}
