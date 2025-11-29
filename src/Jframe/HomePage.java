/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Jframe;

import java.awt.BorderLayout;
import java.awt.Color;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.table.DefaultTableModel;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PiePlot;
import org.jfree.data.general.DefaultPieDataset;
import java.sql.Date;

/**
 *
 * @author shreyashhore
 */
public class HomePage extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(HomePage.class.getName());

    /**
     * Creates new form HomePage
     */
    
    Color mouseEnterColor=new Color(0,0,0);
    Color mouseExitColor=new Color(51,51,51);
    
    DefaultTableModel model;
    public HomePage() {
        initComponents();
        showPieChart();
        setStudentDetailsToTable();
        setBookDetailsToTable();
        getCardsData();
    }
     
    // to set the book details into the table
    
    public void setStudentDetailsToTable(){
        try {
        
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Library_MS","root","");
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("select * from student_details");
        
            while (rs.next()) {
                String studentID = rs.getString("student_id");
                String studentName = rs.getString("name");
                String course = rs.getString("course");
                String branch= rs.getString("branch");
                
                
                
                Object [] obj ={studentID,studentName,course,branch};
                model = (DefaultTableModel)tbl_hstudentdetails.getModel();
                model.addRow(obj);
                
            }
        
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
    
    
    // to set the book details into the table
    
    public void setBookDetailsToTable(){
        try {
        
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Library_MS","root","");
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("select * from managebooks");
        
            while (rs.next()) {
                String bookId = rs.getString("bookID");
                String bookName = rs.getString("name");
                String author = rs.getString("author");
                int quantity = rs.getInt("quantity");
                
                
                Object [] obj ={bookId,bookName,author,quantity};
                model = (DefaultTableModel)tbl_hbookdetails.getModel();
                model.addRow(obj);
                
            }
        
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        
    }
    
    
    
    // setting the data to cards
    
    public void getCardsData(){
        ResultSet rs = null;
        Statement st = null;
        
        long l=System.currentTimeMillis();
        Date todaysDate= new Date(l);
        
        try {
            Connection con = DBConnection.getConnection();
            st= con.createStatement();
            
            // fetching no of books
            
            rs=st.executeQuery("select * from managebooks");
            
            rs.last();
            bookscard.setText(Integer.toString(rs.getRow()));
            
            
            //fetching the no of students
            rs=st.executeQuery("select * from student_details");
            
            rs.last();
            studentscard.setText(Integer.toString(rs.getRow()));
            
            //fetching the no of books issued that are not returned
            rs=st.executeQuery("select * from issue_book_details where status='"+"pending"+"'");
            
            rs.last();
            issuedbookscard.setText(Integer.toString(rs.getRow()));
            
            //fetching the no of defaulter students
            rs=st.executeQuery("select * from issue_book_details where due_date < '"+todaysDate+"' and status = '"+"pending"+"'  ");
            
            rs.last();
            defaulterlistcard.setText(Integer.toString(rs.getRow()));
            
            
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void showPieChart(){
        
        //create dataset
      DefaultPieDataset barDataset = new DefaultPieDataset( );
     
      
        try {
            
            Connection con = DBConnection.getConnection();
            String sql = "select book_name , count(*) as issue_count from issue_book_details group by book_id";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            
            while(rs.next()){
                barDataset.setValue(rs.getString("book_name") , new Double(rs.getDouble("issue_count")));  
                
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
      
      
      //create chart
       JFreeChart piechart = ChartFactory.createPieChart("Issued Book Details",barDataset, true,true,false);//explain
      
        PiePlot piePlot =(PiePlot) piechart.getPlot();
      
       //changing pie chart blocks colors
       piePlot.setSectionPaint("IPhone 5s", new Color(255,255,102));
        piePlot.setSectionPaint("SamSung Grand", new Color(102,255,102));
        piePlot.setSectionPaint("MotoG", new Color(255,102,153));
        piePlot.setSectionPaint("Nokia Lumia", new Color(0,204,204));
      
       
        piePlot.setBackgroundPaint(Color.white);
        
        //create chartPanel to display chart(graph)
        ChartPanel barChartPanel = new ChartPanel(piechart);
        panelPieChart.removeAll();
        panelPieChart.add(barChartPanel, BorderLayout.CENTER);
        panelPieChart.validate();
    }
   
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        jPanel26 = new javax.swing.JPanel();
        jLabel25 = new javax.swing.JLabel();
        jPanel27 = new javax.swing.JPanel();
        jLabel26 = new javax.swing.JLabel();
        jPanel28 = new javax.swing.JPanel();
        jLabel27 = new javax.swing.JLabel();
        jPanel29 = new javax.swing.JPanel();
        jLabel28 = new javax.swing.JLabel();
        jPanel30 = new javax.swing.JPanel();
        jLabel29 = new javax.swing.JLabel();
        jPanel31 = new javax.swing.JPanel();
        jLabel30 = new javax.swing.JLabel();
        jPanel32 = new javax.swing.JPanel();
        jLabel31 = new javax.swing.JLabel();
        jPanel33 = new javax.swing.JPanel();
        jLabel32 = new javax.swing.JLabel();
        jPanel34 = new javax.swing.JPanel();
        jLabel33 = new javax.swing.JLabel();
        jPanel35 = new javax.swing.JPanel();
        jLabel34 = new javax.swing.JLabel();
        jPanel36 = new javax.swing.JPanel();
        jLabel35 = new javax.swing.JLabel();
        jPanel37 = new javax.swing.JPanel();
        jLabel36 = new javax.swing.JLabel();
        jPanel38 = new javax.swing.JPanel();
        jLabel37 = new javax.swing.JLabel();
        jPanel39 = new javax.swing.JPanel();
        jLabel38 = new javax.swing.JLabel();
        jPanel40 = new javax.swing.JPanel();
        jLabel39 = new javax.swing.JLabel();
        jPanel41 = new javax.swing.JPanel();
        jLabel40 = new javax.swing.JLabel();
        jPanel42 = new javax.swing.JPanel();
        jLabel41 = new javax.swing.JLabel();
        jPanel43 = new javax.swing.JPanel();
        jLabel42 = new javax.swing.JLabel();
        jPanel44 = new javax.swing.JPanel();
        jLabel43 = new javax.swing.JLabel();
        jPanel45 = new javax.swing.JPanel();
        jLabel44 = new javax.swing.JLabel();
        jPanel46 = new javax.swing.JPanel();
        jLabel45 = new javax.swing.JLabel();
        jPanel47 = new javax.swing.JPanel();
        jLabel46 = new javax.swing.JLabel();
        jPanel48 = new javax.swing.JPanel();
        jLabel47 = new javax.swing.JLabel();
        jPanel49 = new javax.swing.JPanel();
        jLabel48 = new javax.swing.JLabel();
        jPanel50 = new javax.swing.JPanel();
        jLabel49 = new javax.swing.JLabel();
        jPanel51 = new javax.swing.JPanel();
        jLabel50 = new javax.swing.JLabel();
        jPanel52 = new javax.swing.JPanel();
        jLabel51 = new javax.swing.JLabel();
        jPanel53 = new javax.swing.JPanel();
        jLabel52 = new javax.swing.JLabel();
        jPanel54 = new javax.swing.JPanel();
        jLabel53 = new javax.swing.JLabel();
        jPanel55 = new javax.swing.JPanel();
        jLabel54 = new javax.swing.JLabel();
        jPanel56 = new javax.swing.JPanel();
        jLabel55 = new javax.swing.JLabel();
        jPanel57 = new javax.swing.JPanel();
        jLabel56 = new javax.swing.JLabel();
        jPanel74 = new javax.swing.JPanel();
        jLabel73 = new javax.swing.JLabel();
        jPanel75 = new javax.swing.JPanel();
        jLabel74 = new javax.swing.JLabel();
        jPanel76 = new javax.swing.JPanel();
        jLabel75 = new javax.swing.JLabel();
        jPanel77 = new javax.swing.JPanel();
        jLabel76 = new javax.swing.JLabel();
        jPanel78 = new javax.swing.JPanel();
        jLabel77 = new javax.swing.JLabel();
        jPanel79 = new javax.swing.JPanel();
        jLabel78 = new javax.swing.JLabel();
        jPanel80 = new javax.swing.JPanel();
        jLabel79 = new javax.swing.JLabel();
        jPanel81 = new javax.swing.JPanel();
        jLabel80 = new javax.swing.JLabel();
        jPanel82 = new javax.swing.JPanel();
        jLabel81 = new javax.swing.JLabel();
        jPanel83 = new javax.swing.JPanel();
        jLabel82 = new javax.swing.JLabel();
        jPanel84 = new javax.swing.JPanel();
        jLabel83 = new javax.swing.JLabel();
        jPanel85 = new javax.swing.JPanel();
        jLabel84 = new javax.swing.JLabel();
        jPanel86 = new javax.swing.JPanel();
        jLabel85 = new javax.swing.JLabel();
        jPanel87 = new javax.swing.JPanel();
        jLabel86 = new javax.swing.JLabel();
        jPanel88 = new javax.swing.JPanel();
        jLabel87 = new javax.swing.JLabel();
        jPanel89 = new javax.swing.JPanel();
        jLabel88 = new javax.swing.JLabel();
        jPanel90 = new javax.swing.JPanel();
        jLabel89 = new javax.swing.JLabel();
        jPanel91 = new javax.swing.JPanel();
        jLabel90 = new javax.swing.JLabel();
        jPanel92 = new javax.swing.JPanel();
        jLabel91 = new javax.swing.JLabel();
        jPanel93 = new javax.swing.JPanel();
        jLabel92 = new javax.swing.JLabel();
        jPanel94 = new javax.swing.JPanel();
        jLabel93 = new javax.swing.JLabel();
        jPanel95 = new javax.swing.JPanel();
        jLabel94 = new javax.swing.JLabel();
        jPanel96 = new javax.swing.JPanel();
        jLabel95 = new javax.swing.JLabel();
        jPanel97 = new javax.swing.JPanel();
        jLabel96 = new javax.swing.JLabel();
        jPanel98 = new javax.swing.JPanel();
        jLabel97 = new javax.swing.JLabel();
        jPanel99 = new javax.swing.JPanel();
        jLabel98 = new javax.swing.JLabel();
        jPanel100 = new javax.swing.JPanel();
        jLabel99 = new javax.swing.JLabel();
        jPanel101 = new javax.swing.JPanel();
        jLabel100 = new javax.swing.JLabel();
        jPanel102 = new javax.swing.JPanel();
        jLabel101 = new javax.swing.JLabel();
        jPanel103 = new javax.swing.JPanel();
        jLabel102 = new javax.swing.JLabel();
        jPanel104 = new javax.swing.JPanel();
        jLabel103 = new javax.swing.JLabel();
        jPanel105 = new javax.swing.JPanel();
        jLabel104 = new javax.swing.JLabel();
        jPanel106 = new javax.swing.JPanel();
        jLabel105 = new javax.swing.JLabel();
        jPanel107 = new javax.swing.JPanel();
        jLabel106 = new javax.swing.JLabel();
        jPanel108 = new javax.swing.JPanel();
        jLabel107 = new javax.swing.JLabel();
        jPanel109 = new javax.swing.JPanel();
        jLabel108 = new javax.swing.JLabel();
        jPanel110 = new javax.swing.JPanel();
        jLabel109 = new javax.swing.JLabel();
        jPanel111 = new javax.swing.JPanel();
        jLabel110 = new javax.swing.JLabel();
        jPanel112 = new javax.swing.JPanel();
        jLabel111 = new javax.swing.JLabel();
        jPanel113 = new javax.swing.JPanel();
        jLabel112 = new javax.swing.JLabel();
        jPanel114 = new javax.swing.JPanel();
        jLabel113 = new javax.swing.JLabel();
        jPanel115 = new javax.swing.JPanel();
        jLabel114 = new javax.swing.JLabel();
        jPanel116 = new javax.swing.JPanel();
        jLabel115 = new javax.swing.JLabel();
        jPanel117 = new javax.swing.JPanel();
        jLabel116 = new javax.swing.JLabel();
        jPanel118 = new javax.swing.JPanel();
        jLabel117 = new javax.swing.JLabel();
        jPanel119 = new javax.swing.JPanel();
        jLabel118 = new javax.swing.JLabel();
        jPanel120 = new javax.swing.JPanel();
        jLabel119 = new javax.swing.JLabel();
        jPanel121 = new javax.swing.JPanel();
        jLabel120 = new javax.swing.JLabel();
        jPanel122 = new javax.swing.JPanel();
        jLabel121 = new javax.swing.JLabel();
        jPanel123 = new javax.swing.JPanel();
        jLabel122 = new javax.swing.JLabel();
        jPanel124 = new javax.swing.JPanel();
        jLabel123 = new javax.swing.JLabel();
        jPanel125 = new javax.swing.JPanel();
        jLabel124 = new javax.swing.JLabel();
        jPanel126 = new javax.swing.JPanel();
        jLabel125 = new javax.swing.JLabel();
        jPanel127 = new javax.swing.JPanel();
        jLabel126 = new javax.swing.JLabel();
        jPanel128 = new javax.swing.JPanel();
        jLabel127 = new javax.swing.JLabel();
        jPanel129 = new javax.swing.JPanel();
        jLabel128 = new javax.swing.JLabel();
        jPanel130 = new javax.swing.JPanel();
        jLabel129 = new javax.swing.JLabel();
        jPanel131 = new javax.swing.JPanel();
        jLabel130 = new javax.swing.JLabel();
        jPanel132 = new javax.swing.JPanel();
        jLabel131 = new javax.swing.JLabel();
        jPanel133 = new javax.swing.JPanel();
        jLabel132 = new javax.swing.JLabel();
        jPanel134 = new javax.swing.JPanel();
        jLabel133 = new javax.swing.JLabel();
        jPanel135 = new javax.swing.JPanel();
        jLabel134 = new javax.swing.JLabel();
        jPanel136 = new javax.swing.JPanel();
        jLabel135 = new javax.swing.JLabel();
        jPanel137 = new javax.swing.JPanel();
        jLabel136 = new javax.swing.JLabel();
        jPanel138 = new javax.swing.JPanel();
        jLabel137 = new javax.swing.JLabel();
        jPanel139 = new javax.swing.JPanel();
        jLabel138 = new javax.swing.JLabel();
        jPanel140 = new javax.swing.JPanel();
        jLabel139 = new javax.swing.JLabel();
        jPanel141 = new javax.swing.JPanel();
        jLabel140 = new javax.swing.JLabel();
        jPanel142 = new javax.swing.JPanel();
        jLabel141 = new javax.swing.JLabel();
        jPanel143 = new javax.swing.JPanel();
        jLabel142 = new javax.swing.JLabel();
        jPanel144 = new javax.swing.JPanel();
        jLabel143 = new javax.swing.JLabel();
        jPanel145 = new javax.swing.JPanel();
        jLabel144 = new javax.swing.JLabel();
        jPanel146 = new javax.swing.JPanel();
        jLabel145 = new javax.swing.JLabel();
        jPanel147 = new javax.swing.JPanel();
        jLabel146 = new javax.swing.JLabel();
        jPanel148 = new javax.swing.JPanel();
        jLabel147 = new javax.swing.JLabel();
        jPanel149 = new javax.swing.JPanel();
        jLabel148 = new javax.swing.JLabel();
        jPanel150 = new javax.swing.JPanel();
        jLabel149 = new javax.swing.JLabel();
        jPanel151 = new javax.swing.JPanel();
        jLabel150 = new javax.swing.JLabel();
        jPanel152 = new javax.swing.JPanel();
        jLabel151 = new javax.swing.JLabel();
        jPanel153 = new javax.swing.JPanel();
        jLabel152 = new javax.swing.JLabel();
        jPanel58 = new javax.swing.JPanel();
        jLabel57 = new javax.swing.JLabel();
        jPanel59 = new javax.swing.JPanel();
        jLabel58 = new javax.swing.JLabel();
        jPanel60 = new javax.swing.JPanel();
        jLabel59 = new javax.swing.JLabel();
        jPanel61 = new javax.swing.JPanel();
        jLabel60 = new javax.swing.JLabel();
        jPanel62 = new javax.swing.JPanel();
        jLabel61 = new javax.swing.JLabel();
        jPanel63 = new javax.swing.JPanel();
        jLabel62 = new javax.swing.JLabel();
        jPanel64 = new javax.swing.JPanel();
        jLabel63 = new javax.swing.JLabel();
        jPanel65 = new javax.swing.JPanel();
        jLabel64 = new javax.swing.JLabel();
        jPanel66 = new javax.swing.JPanel();
        jLabel65 = new javax.swing.JLabel();
        jPanel67 = new javax.swing.JPanel();
        jLabel66 = new javax.swing.JLabel();
        jPanel68 = new javax.swing.JPanel();
        jLabel67 = new javax.swing.JLabel();
        jPanel69 = new javax.swing.JPanel();
        jLabel68 = new javax.swing.JLabel();
        jPanel70 = new javax.swing.JPanel();
        jLabel69 = new javax.swing.JLabel();
        jPanel71 = new javax.swing.JPanel();
        jLabel70 = new javax.swing.JLabel();
        jPanel72 = new javax.swing.JPanel();
        jLabel71 = new javax.swing.JLabel();
        jPanel73 = new javax.swing.JPanel();
        jLabel72 = new javax.swing.JLabel();
        jPanel170 = new javax.swing.JPanel();
        jLabel169 = new javax.swing.JLabel();
        jPanel171 = new javax.swing.JPanel();
        jLabel170 = new javax.swing.JLabel();
        jPanel172 = new javax.swing.JPanel();
        jLabel171 = new javax.swing.JLabel();
        jPanel173 = new javax.swing.JPanel();
        jLabel172 = new javax.swing.JLabel();
        jPanel174 = new javax.swing.JPanel();
        jLabel173 = new javax.swing.JLabel();
        jPanel175 = new javax.swing.JPanel();
        jLabel174 = new javax.swing.JLabel();
        jPanel176 = new javax.swing.JPanel();
        jLabel175 = new javax.swing.JLabel();
        jPanel177 = new javax.swing.JPanel();
        jLabel176 = new javax.swing.JLabel();
        jPanel178 = new javax.swing.JPanel();
        jLabel177 = new javax.swing.JLabel();
        jPanel179 = new javax.swing.JPanel();
        jLabel178 = new javax.swing.JLabel();
        jPanel180 = new javax.swing.JPanel();
        jLabel179 = new javax.swing.JLabel();
        jPanel181 = new javax.swing.JPanel();
        jLabel180 = new javax.swing.JLabel();
        jPanel182 = new javax.swing.JPanel();
        jLabel181 = new javax.swing.JLabel();
        jPanel183 = new javax.swing.JPanel();
        jLabel182 = new javax.swing.JLabel();
        jPanel184 = new javax.swing.JPanel();
        jLabel183 = new javax.swing.JLabel();
        jPanel185 = new javax.swing.JPanel();
        jLabel184 = new javax.swing.JLabel();
        jPanel186 = new javax.swing.JPanel();
        jLabel185 = new javax.swing.JLabel();
        jPanel187 = new javax.swing.JPanel();
        jLabel186 = new javax.swing.JLabel();
        jPanel188 = new javax.swing.JPanel();
        jLabel187 = new javax.swing.JLabel();
        jPanel189 = new javax.swing.JPanel();
        jLabel188 = new javax.swing.JLabel();
        jPanel190 = new javax.swing.JPanel();
        jLabel189 = new javax.swing.JLabel();
        jPanel191 = new javax.swing.JPanel();
        jLabel190 = new javax.swing.JLabel();
        jPanel192 = new javax.swing.JPanel();
        jLabel191 = new javax.swing.JLabel();
        jPanel193 = new javax.swing.JPanel();
        jLabel192 = new javax.swing.JLabel();
        jPanel194 = new javax.swing.JPanel();
        jLabel193 = new javax.swing.JLabel();
        jPanel195 = new javax.swing.JPanel();
        jLabel194 = new javax.swing.JLabel();
        jPanel196 = new javax.swing.JPanel();
        jLabel195 = new javax.swing.JLabel();
        jPanel197 = new javax.swing.JPanel();
        jLabel196 = new javax.swing.JLabel();
        jPanel198 = new javax.swing.JPanel();
        jLabel197 = new javax.swing.JLabel();
        jPanel199 = new javax.swing.JPanel();
        jLabel198 = new javax.swing.JLabel();
        jPanel200 = new javax.swing.JPanel();
        jLabel199 = new javax.swing.JLabel();
        jPanel201 = new javax.swing.JPanel();
        jLabel200 = new javax.swing.JLabel();
        jPanel154 = new javax.swing.JPanel();
        jLabel153 = new javax.swing.JLabel();
        jPanel155 = new javax.swing.JPanel();
        jLabel154 = new javax.swing.JLabel();
        jPanel156 = new javax.swing.JPanel();
        jLabel155 = new javax.swing.JLabel();
        jPanel157 = new javax.swing.JPanel();
        jLabel156 = new javax.swing.JLabel();
        jPanel158 = new javax.swing.JPanel();
        jLabel157 = new javax.swing.JLabel();
        jPanel159 = new javax.swing.JPanel();
        jLabel158 = new javax.swing.JLabel();
        jPanel160 = new javax.swing.JPanel();
        jLabel159 = new javax.swing.JLabel();
        jPanel161 = new javax.swing.JPanel();
        jLabel160 = new javax.swing.JLabel();
        jPanel162 = new javax.swing.JPanel();
        jLabel161 = new javax.swing.JLabel();
        jPanel163 = new javax.swing.JPanel();
        jLabel162 = new javax.swing.JLabel();
        jPanel164 = new javax.swing.JPanel();
        jLabel163 = new javax.swing.JLabel();
        jPanel165 = new javax.swing.JPanel();
        jLabel164 = new javax.swing.JLabel();
        jPanel166 = new javax.swing.JPanel();
        jLabel165 = new javax.swing.JLabel();
        jPanel167 = new javax.swing.JPanel();
        jLabel166 = new javax.swing.JLabel();
        jPanel168 = new javax.swing.JPanel();
        jLabel167 = new javax.swing.JLabel();
        jPanel169 = new javax.swing.JPanel();
        jLabel168 = new javax.swing.JLabel();
        jPanel202 = new javax.swing.JPanel();
        jLabel201 = new javax.swing.JLabel();
        jPanel203 = new javax.swing.JPanel();
        jLabel202 = new javax.swing.JLabel();
        jPanel204 = new javax.swing.JPanel();
        jLabel203 = new javax.swing.JLabel();
        jPanel205 = new javax.swing.JPanel();
        jLabel204 = new javax.swing.JLabel();
        jPanel206 = new javax.swing.JPanel();
        jLabel205 = new javax.swing.JLabel();
        jPanel207 = new javax.swing.JPanel();
        jLabel206 = new javax.swing.JLabel();
        jPanel208 = new javax.swing.JPanel();
        jLabel207 = new javax.swing.JLabel();
        jPanel209 = new javax.swing.JPanel();
        jLabel208 = new javax.swing.JLabel();
        jPanel210 = new javax.swing.JPanel();
        jLabel209 = new javax.swing.JLabel();
        jPanel211 = new javax.swing.JPanel();
        jLabel210 = new javax.swing.JLabel();
        jPanel212 = new javax.swing.JPanel();
        jLabel211 = new javax.swing.JLabel();
        jPanel213 = new javax.swing.JPanel();
        jLabel212 = new javax.swing.JLabel();
        jPanel214 = new javax.swing.JPanel();
        jLabel213 = new javax.swing.JLabel();
        jPanel215 = new javax.swing.JPanel();
        jLabel214 = new javax.swing.JLabel();
        jPanel216 = new javax.swing.JPanel();
        jLabel215 = new javax.swing.JLabel();
        jPanel217 = new javax.swing.JPanel();
        jLabel216 = new javax.swing.JLabel();
        jPanel11 = new javax.swing.JPanel();
        jPanel12 = new javax.swing.JPanel();
        jPanel13 = new javax.swing.JPanel();
        bookscard = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        studentscard = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jPanel15 = new javax.swing.JPanel();
        issuedbookscard = new javax.swing.JLabel();
        jPanel16 = new javax.swing.JPanel();
        defaulterlistcard = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_hstudentdetails = new rojerusan.RSTableMetro();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbl_hbookdetails = new rojerusan.RSTableMetro();
        panelPieChart = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(102, 102, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setFont(new java.awt.Font("Helvetica Neue", 0, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 130, 89, 12));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_menu_48px_1.png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, -1, 70));

        jPanel8.setBackground(new java.awt.Color(51, 51, 51));
        jPanel1.add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 10, 5, 50));
        jPanel8.getAccessibleContext().setAccessibleDescription("");

        jLabel4.setFont(new java.awt.Font("Apple LiGothic", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/male_user_50px.png"))); // NOI18N
        jLabel4.setText("Welcome, Admin");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(1090, 0, 210, 70));

        jLabel5.setFont(new java.awt.Font("Georgia", 1, 28)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Library Management System");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 0, 460, 70));

        jLabel3.setFont(new java.awt.Font("DecoType Naskh", 1, 30)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("x");
        jLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel3MouseClicked(evt);
            }
        });
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(1320, 0, 30, 70));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1350, 70));

        jPanel9.setBackground(new java.awt.Color(51, 51, 51));
        jPanel9.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel26.setBackground(new java.awt.Color(255, 51, 0));
        jPanel26.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel25.setBackground(new java.awt.Color(255, 255, 255));
        jLabel25.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(255, 255, 255));
        jLabel25.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel25.setText(" Home Page");
        jLabel25.setToolTipText("");
        jPanel26.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel27.setBackground(new java.awt.Color(255, 51, 0));
        jPanel27.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel26.setBackground(new java.awt.Color(255, 255, 255));
        jLabel26.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(255, 255, 255));
        jLabel26.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel26.setText(" Home Page");
        jLabel26.setToolTipText("");
        jPanel27.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel26.add(jPanel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel28.setBackground(new java.awt.Color(255, 51, 0));
        jPanel28.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel27.setBackground(new java.awt.Color(255, 255, 255));
        jLabel27.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(255, 255, 255));
        jLabel27.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel27.setText(" Home Page");
        jLabel27.setToolTipText("");
        jPanel28.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel29.setBackground(new java.awt.Color(255, 51, 0));
        jPanel29.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel28.setBackground(new java.awt.Color(255, 255, 255));
        jLabel28.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(255, 255, 255));
        jLabel28.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel28.setText(" Home Page");
        jLabel28.setToolTipText("");
        jPanel29.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel28.add(jPanel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel26.add(jPanel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel30.setBackground(new java.awt.Color(255, 51, 0));
        jPanel30.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel29.setBackground(new java.awt.Color(255, 255, 255));
        jLabel29.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(255, 255, 255));
        jLabel29.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel29.setText(" Home Page");
        jLabel29.setToolTipText("");
        jPanel30.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel31.setBackground(new java.awt.Color(255, 51, 0));
        jPanel31.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel30.setBackground(new java.awt.Color(255, 255, 255));
        jLabel30.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel30.setForeground(new java.awt.Color(255, 255, 255));
        jLabel30.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel30.setText(" Home Page");
        jLabel30.setToolTipText("");
        jPanel31.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel30.add(jPanel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel32.setBackground(new java.awt.Color(255, 51, 0));
        jPanel32.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel31.setBackground(new java.awt.Color(255, 255, 255));
        jLabel31.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel31.setForeground(new java.awt.Color(255, 255, 255));
        jLabel31.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel31.setText(" Home Page");
        jLabel31.setToolTipText("");
        jPanel32.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel33.setBackground(new java.awt.Color(255, 51, 0));
        jPanel33.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel32.setBackground(new java.awt.Color(255, 255, 255));
        jLabel32.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel32.setForeground(new java.awt.Color(255, 255, 255));
        jLabel32.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel32.setText(" Home Page");
        jLabel32.setToolTipText("");
        jPanel33.add(jLabel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel32.add(jPanel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel30.add(jPanel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel26.add(jPanel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel34.setBackground(new java.awt.Color(255, 51, 0));
        jPanel34.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel33.setBackground(new java.awt.Color(255, 255, 255));
        jLabel33.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel33.setForeground(new java.awt.Color(255, 255, 255));
        jLabel33.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel33.setText(" Home Page");
        jLabel33.setToolTipText("");
        jPanel34.add(jLabel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel35.setBackground(new java.awt.Color(255, 51, 0));
        jPanel35.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel34.setBackground(new java.awt.Color(255, 255, 255));
        jLabel34.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel34.setForeground(new java.awt.Color(255, 255, 255));
        jLabel34.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel34.setText(" Home Page");
        jLabel34.setToolTipText("");
        jPanel35.add(jLabel34, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel34.add(jPanel35, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel36.setBackground(new java.awt.Color(255, 51, 0));
        jPanel36.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel35.setBackground(new java.awt.Color(255, 255, 255));
        jLabel35.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel35.setForeground(new java.awt.Color(255, 255, 255));
        jLabel35.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel35.setText(" Home Page");
        jLabel35.setToolTipText("");
        jPanel36.add(jLabel35, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel37.setBackground(new java.awt.Color(255, 51, 0));
        jPanel37.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel36.setBackground(new java.awt.Color(255, 255, 255));
        jLabel36.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel36.setForeground(new java.awt.Color(255, 255, 255));
        jLabel36.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel36.setText(" Home Page");
        jLabel36.setToolTipText("");
        jPanel37.add(jLabel36, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel36.add(jPanel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel34.add(jPanel36, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel38.setBackground(new java.awt.Color(255, 51, 0));
        jPanel38.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel37.setBackground(new java.awt.Color(255, 255, 255));
        jLabel37.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel37.setForeground(new java.awt.Color(255, 255, 255));
        jLabel37.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel37.setText(" Home Page");
        jLabel37.setToolTipText("");
        jPanel38.add(jLabel37, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel39.setBackground(new java.awt.Color(255, 51, 0));
        jPanel39.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel38.setBackground(new java.awt.Color(255, 255, 255));
        jLabel38.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel38.setForeground(new java.awt.Color(255, 255, 255));
        jLabel38.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel38.setText(" Home Page");
        jLabel38.setToolTipText("");
        jPanel39.add(jLabel38, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel38.add(jPanel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel40.setBackground(new java.awt.Color(255, 51, 0));
        jPanel40.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel39.setBackground(new java.awt.Color(255, 255, 255));
        jLabel39.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel39.setForeground(new java.awt.Color(255, 255, 255));
        jLabel39.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel39.setText(" Home Page");
        jLabel39.setToolTipText("");
        jPanel40.add(jLabel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel41.setBackground(new java.awt.Color(255, 51, 0));
        jPanel41.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel40.setBackground(new java.awt.Color(255, 255, 255));
        jLabel40.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel40.setForeground(new java.awt.Color(255, 255, 255));
        jLabel40.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel40.setText(" Home Page");
        jLabel40.setToolTipText("");
        jPanel41.add(jLabel40, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel40.add(jPanel41, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel38.add(jPanel40, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel34.add(jPanel38, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel26.add(jPanel34, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel9.add(jPanel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel42.setBackground(new java.awt.Color(51, 51, 51));
        jPanel42.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel41.setBackground(new java.awt.Color(255, 255, 255));
        jLabel41.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel41.setForeground(new java.awt.Color(153, 153, 153));
        jLabel41.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Library_26px_1.png"))); // NOI18N
        jLabel41.setText(" LMS Dashboard");
        jLabel41.setToolTipText("");
        jPanel42.add(jLabel41, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 190, 60));

        jPanel43.setBackground(new java.awt.Color(255, 51, 0));
        jPanel43.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel42.setBackground(new java.awt.Color(255, 255, 255));
        jLabel42.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel42.setForeground(new java.awt.Color(255, 255, 255));
        jLabel42.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel42.setText(" Home Page");
        jLabel42.setToolTipText("");
        jPanel43.add(jLabel42, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel42.add(jPanel43, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel44.setBackground(new java.awt.Color(255, 51, 0));
        jPanel44.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel43.setBackground(new java.awt.Color(255, 255, 255));
        jLabel43.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel43.setForeground(new java.awt.Color(255, 255, 255));
        jLabel43.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel43.setText(" Home Page");
        jLabel43.setToolTipText("");
        jPanel44.add(jLabel43, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel45.setBackground(new java.awt.Color(255, 51, 0));
        jPanel45.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel44.setBackground(new java.awt.Color(255, 255, 255));
        jLabel44.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel44.setForeground(new java.awt.Color(255, 255, 255));
        jLabel44.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel44.setText(" Home Page");
        jLabel44.setToolTipText("");
        jPanel45.add(jLabel44, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel44.add(jPanel45, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel42.add(jPanel44, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel46.setBackground(new java.awt.Color(255, 51, 0));
        jPanel46.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel45.setBackground(new java.awt.Color(255, 255, 255));
        jLabel45.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel45.setForeground(new java.awt.Color(255, 255, 255));
        jLabel45.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel45.setText(" Home Page");
        jLabel45.setToolTipText("");
        jPanel46.add(jLabel45, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel47.setBackground(new java.awt.Color(255, 51, 0));
        jPanel47.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel46.setBackground(new java.awt.Color(255, 255, 255));
        jLabel46.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel46.setForeground(new java.awt.Color(255, 255, 255));
        jLabel46.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel46.setText(" Home Page");
        jLabel46.setToolTipText("");
        jPanel47.add(jLabel46, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel46.add(jPanel47, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel48.setBackground(new java.awt.Color(255, 51, 0));
        jPanel48.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel47.setBackground(new java.awt.Color(255, 255, 255));
        jLabel47.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel47.setForeground(new java.awt.Color(255, 255, 255));
        jLabel47.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel47.setText(" Home Page");
        jLabel47.setToolTipText("");
        jPanel48.add(jLabel47, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel49.setBackground(new java.awt.Color(255, 51, 0));
        jPanel49.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel48.setBackground(new java.awt.Color(255, 255, 255));
        jLabel48.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel48.setForeground(new java.awt.Color(255, 255, 255));
        jLabel48.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel48.setText(" Home Page");
        jLabel48.setToolTipText("");
        jPanel49.add(jLabel48, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel48.add(jPanel49, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel46.add(jPanel48, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel42.add(jPanel46, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel50.setBackground(new java.awt.Color(255, 51, 0));
        jPanel50.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel49.setBackground(new java.awt.Color(255, 255, 255));
        jLabel49.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel49.setForeground(new java.awt.Color(255, 255, 255));
        jLabel49.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel49.setText(" Home Page");
        jLabel49.setToolTipText("");
        jPanel50.add(jLabel49, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel51.setBackground(new java.awt.Color(255, 51, 0));
        jPanel51.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel50.setBackground(new java.awt.Color(255, 255, 255));
        jLabel50.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel50.setForeground(new java.awt.Color(255, 255, 255));
        jLabel50.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel50.setText(" Home Page");
        jLabel50.setToolTipText("");
        jPanel51.add(jLabel50, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel50.add(jPanel51, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel52.setBackground(new java.awt.Color(255, 51, 0));
        jPanel52.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel51.setBackground(new java.awt.Color(255, 255, 255));
        jLabel51.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel51.setForeground(new java.awt.Color(255, 255, 255));
        jLabel51.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel51.setText(" Home Page");
        jLabel51.setToolTipText("");
        jPanel52.add(jLabel51, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel53.setBackground(new java.awt.Color(255, 51, 0));
        jPanel53.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel52.setBackground(new java.awt.Color(255, 255, 255));
        jLabel52.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel52.setForeground(new java.awt.Color(255, 255, 255));
        jLabel52.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel52.setText(" Home Page");
        jLabel52.setToolTipText("");
        jPanel53.add(jLabel52, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel52.add(jPanel53, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel50.add(jPanel52, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel54.setBackground(new java.awt.Color(255, 51, 0));
        jPanel54.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel53.setBackground(new java.awt.Color(255, 255, 255));
        jLabel53.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel53.setForeground(new java.awt.Color(255, 255, 255));
        jLabel53.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel53.setText(" Home Page");
        jLabel53.setToolTipText("");
        jPanel54.add(jLabel53, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel55.setBackground(new java.awt.Color(255, 51, 0));
        jPanel55.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel54.setBackground(new java.awt.Color(255, 255, 255));
        jLabel54.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel54.setForeground(new java.awt.Color(255, 255, 255));
        jLabel54.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel54.setText(" Home Page");
        jLabel54.setToolTipText("");
        jPanel55.add(jLabel54, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel54.add(jPanel55, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel56.setBackground(new java.awt.Color(255, 51, 0));
        jPanel56.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel55.setBackground(new java.awt.Color(255, 255, 255));
        jLabel55.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel55.setForeground(new java.awt.Color(255, 255, 255));
        jLabel55.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel55.setText(" Home Page");
        jLabel55.setToolTipText("");
        jPanel56.add(jLabel55, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel57.setBackground(new java.awt.Color(255, 51, 0));
        jPanel57.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel56.setBackground(new java.awt.Color(255, 255, 255));
        jLabel56.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel56.setForeground(new java.awt.Color(255, 255, 255));
        jLabel56.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel56.setText(" Home Page");
        jLabel56.setToolTipText("");
        jPanel57.add(jLabel56, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel56.add(jPanel57, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel54.add(jPanel56, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel50.add(jPanel54, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel42.add(jPanel50, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel9.add(jPanel42, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 120, 280, 55));

        jPanel74.setBackground(new java.awt.Color(51, 51, 51));
        jPanel74.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel73.setBackground(new java.awt.Color(255, 255, 255));
        jLabel73.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel73.setForeground(new java.awt.Color(153, 153, 153));
        jLabel73.setText(" Features");
        jLabel73.setToolTipText("");
        jPanel74.add(jLabel73, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 190, 60));

        jPanel75.setBackground(new java.awt.Color(255, 51, 0));
        jPanel75.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel74.setBackground(new java.awt.Color(255, 255, 255));
        jLabel74.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel74.setForeground(new java.awt.Color(255, 255, 255));
        jLabel74.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel74.setText(" Home Page");
        jLabel74.setToolTipText("");
        jPanel75.add(jLabel74, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel74.add(jPanel75, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel76.setBackground(new java.awt.Color(255, 51, 0));
        jPanel76.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel75.setBackground(new java.awt.Color(255, 255, 255));
        jLabel75.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel75.setForeground(new java.awt.Color(255, 255, 255));
        jLabel75.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel75.setText(" Home Page");
        jLabel75.setToolTipText("");
        jPanel76.add(jLabel75, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel77.setBackground(new java.awt.Color(255, 51, 0));
        jPanel77.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel76.setBackground(new java.awt.Color(255, 255, 255));
        jLabel76.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel76.setForeground(new java.awt.Color(255, 255, 255));
        jLabel76.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel76.setText(" Home Page");
        jLabel76.setToolTipText("");
        jPanel77.add(jLabel76, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel76.add(jPanel77, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel74.add(jPanel76, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel78.setBackground(new java.awt.Color(255, 51, 0));
        jPanel78.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel77.setBackground(new java.awt.Color(255, 255, 255));
        jLabel77.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel77.setForeground(new java.awt.Color(255, 255, 255));
        jLabel77.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel77.setText(" Home Page");
        jLabel77.setToolTipText("");
        jPanel78.add(jLabel77, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel79.setBackground(new java.awt.Color(255, 51, 0));
        jPanel79.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel78.setBackground(new java.awt.Color(255, 255, 255));
        jLabel78.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel78.setForeground(new java.awt.Color(255, 255, 255));
        jLabel78.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel78.setText(" Home Page");
        jLabel78.setToolTipText("");
        jPanel79.add(jLabel78, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel78.add(jPanel79, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel80.setBackground(new java.awt.Color(255, 51, 0));
        jPanel80.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel79.setBackground(new java.awt.Color(255, 255, 255));
        jLabel79.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel79.setForeground(new java.awt.Color(255, 255, 255));
        jLabel79.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel79.setText(" Home Page");
        jLabel79.setToolTipText("");
        jPanel80.add(jLabel79, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel81.setBackground(new java.awt.Color(255, 51, 0));
        jPanel81.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel80.setBackground(new java.awt.Color(255, 255, 255));
        jLabel80.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel80.setForeground(new java.awt.Color(255, 255, 255));
        jLabel80.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel80.setText(" Home Page");
        jLabel80.setToolTipText("");
        jPanel81.add(jLabel80, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel80.add(jPanel81, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel78.add(jPanel80, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel74.add(jPanel78, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel82.setBackground(new java.awt.Color(255, 51, 0));
        jPanel82.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel81.setBackground(new java.awt.Color(255, 255, 255));
        jLabel81.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel81.setForeground(new java.awt.Color(255, 255, 255));
        jLabel81.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel81.setText(" Home Page");
        jLabel81.setToolTipText("");
        jPanel82.add(jLabel81, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel83.setBackground(new java.awt.Color(255, 51, 0));
        jPanel83.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel82.setBackground(new java.awt.Color(255, 255, 255));
        jLabel82.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel82.setForeground(new java.awt.Color(255, 255, 255));
        jLabel82.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel82.setText(" Home Page");
        jLabel82.setToolTipText("");
        jPanel83.add(jLabel82, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel82.add(jPanel83, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel84.setBackground(new java.awt.Color(255, 51, 0));
        jPanel84.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel83.setBackground(new java.awt.Color(255, 255, 255));
        jLabel83.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel83.setForeground(new java.awt.Color(255, 255, 255));
        jLabel83.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel83.setText(" Home Page");
        jLabel83.setToolTipText("");
        jPanel84.add(jLabel83, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel85.setBackground(new java.awt.Color(255, 51, 0));
        jPanel85.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel84.setBackground(new java.awt.Color(255, 255, 255));
        jLabel84.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel84.setForeground(new java.awt.Color(255, 255, 255));
        jLabel84.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel84.setText(" Home Page");
        jLabel84.setToolTipText("");
        jPanel85.add(jLabel84, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel84.add(jPanel85, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel82.add(jPanel84, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel86.setBackground(new java.awt.Color(255, 51, 0));
        jPanel86.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel85.setBackground(new java.awt.Color(255, 255, 255));
        jLabel85.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel85.setForeground(new java.awt.Color(255, 255, 255));
        jLabel85.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel85.setText(" Home Page");
        jLabel85.setToolTipText("");
        jPanel86.add(jLabel85, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel87.setBackground(new java.awt.Color(255, 51, 0));
        jPanel87.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel86.setBackground(new java.awt.Color(255, 255, 255));
        jLabel86.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel86.setForeground(new java.awt.Color(255, 255, 255));
        jLabel86.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel86.setText(" Home Page");
        jLabel86.setToolTipText("");
        jPanel87.add(jLabel86, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel86.add(jPanel87, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel88.setBackground(new java.awt.Color(255, 51, 0));
        jPanel88.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel87.setBackground(new java.awt.Color(255, 255, 255));
        jLabel87.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel87.setForeground(new java.awt.Color(255, 255, 255));
        jLabel87.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel87.setText(" Home Page");
        jLabel87.setToolTipText("");
        jPanel88.add(jLabel87, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel89.setBackground(new java.awt.Color(255, 51, 0));
        jPanel89.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel88.setBackground(new java.awt.Color(255, 255, 255));
        jLabel88.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel88.setForeground(new java.awt.Color(255, 255, 255));
        jLabel88.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel88.setText(" Home Page");
        jLabel88.setToolTipText("");
        jPanel89.add(jLabel88, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel88.add(jPanel89, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel86.add(jPanel88, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel82.add(jPanel86, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel74.add(jPanel82, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel9.add(jPanel74, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 170, 280, 55));

        jPanel90.setBackground(new java.awt.Color(51, 51, 51));
        jPanel90.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel89.setBackground(new java.awt.Color(255, 255, 255));
        jLabel89.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel89.setForeground(new java.awt.Color(153, 153, 153));
        jLabel89.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Book_26px.png"))); // NOI18N
        jLabel89.setText("Manage Books");
        jLabel89.setToolTipText("");
        jLabel89.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel89MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel89MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel89MouseExited(evt);
            }
        });
        jPanel90.add(jLabel89, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 190, 60));

        jPanel91.setBackground(new java.awt.Color(255, 51, 0));
        jPanel91.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel90.setBackground(new java.awt.Color(255, 255, 255));
        jLabel90.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel90.setForeground(new java.awt.Color(255, 255, 255));
        jLabel90.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel90.setText(" Home Page");
        jLabel90.setToolTipText("");
        jPanel91.add(jLabel90, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel90.add(jPanel91, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel92.setBackground(new java.awt.Color(255, 51, 0));
        jPanel92.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel91.setBackground(new java.awt.Color(255, 255, 255));
        jLabel91.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel91.setForeground(new java.awt.Color(255, 255, 255));
        jLabel91.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel91.setText(" Home Page");
        jLabel91.setToolTipText("");
        jPanel92.add(jLabel91, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel93.setBackground(new java.awt.Color(255, 51, 0));
        jPanel93.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel92.setBackground(new java.awt.Color(255, 255, 255));
        jLabel92.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel92.setForeground(new java.awt.Color(255, 255, 255));
        jLabel92.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel92.setText(" Home Page");
        jLabel92.setToolTipText("");
        jPanel93.add(jLabel92, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel92.add(jPanel93, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel90.add(jPanel92, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel94.setBackground(new java.awt.Color(255, 51, 0));
        jPanel94.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel93.setBackground(new java.awt.Color(255, 255, 255));
        jLabel93.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel93.setForeground(new java.awt.Color(255, 255, 255));
        jLabel93.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel93.setText(" Home Page");
        jLabel93.setToolTipText("");
        jPanel94.add(jLabel93, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel95.setBackground(new java.awt.Color(255, 51, 0));
        jPanel95.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel94.setBackground(new java.awt.Color(255, 255, 255));
        jLabel94.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel94.setForeground(new java.awt.Color(255, 255, 255));
        jLabel94.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel94.setText(" Home Page");
        jLabel94.setToolTipText("");
        jPanel95.add(jLabel94, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel94.add(jPanel95, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel96.setBackground(new java.awt.Color(255, 51, 0));
        jPanel96.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel95.setBackground(new java.awt.Color(255, 255, 255));
        jLabel95.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel95.setForeground(new java.awt.Color(255, 255, 255));
        jLabel95.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel95.setText(" Home Page");
        jLabel95.setToolTipText("");
        jPanel96.add(jLabel95, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel97.setBackground(new java.awt.Color(255, 51, 0));
        jPanel97.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel96.setBackground(new java.awt.Color(255, 255, 255));
        jLabel96.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel96.setForeground(new java.awt.Color(255, 255, 255));
        jLabel96.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel96.setText(" Home Page");
        jLabel96.setToolTipText("");
        jPanel97.add(jLabel96, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel96.add(jPanel97, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel94.add(jPanel96, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel90.add(jPanel94, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel98.setBackground(new java.awt.Color(255, 51, 0));
        jPanel98.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel97.setBackground(new java.awt.Color(255, 255, 255));
        jLabel97.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel97.setForeground(new java.awt.Color(255, 255, 255));
        jLabel97.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel97.setText(" Home Page");
        jLabel97.setToolTipText("");
        jPanel98.add(jLabel97, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel99.setBackground(new java.awt.Color(255, 51, 0));
        jPanel99.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel98.setBackground(new java.awt.Color(255, 255, 255));
        jLabel98.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel98.setForeground(new java.awt.Color(255, 255, 255));
        jLabel98.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel98.setText(" Home Page");
        jLabel98.setToolTipText("");
        jPanel99.add(jLabel98, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel98.add(jPanel99, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel100.setBackground(new java.awt.Color(255, 51, 0));
        jPanel100.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel99.setBackground(new java.awt.Color(255, 255, 255));
        jLabel99.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel99.setForeground(new java.awt.Color(255, 255, 255));
        jLabel99.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel99.setText(" Home Page");
        jLabel99.setToolTipText("");
        jPanel100.add(jLabel99, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel101.setBackground(new java.awt.Color(255, 51, 0));
        jPanel101.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel100.setBackground(new java.awt.Color(255, 255, 255));
        jLabel100.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel100.setForeground(new java.awt.Color(255, 255, 255));
        jLabel100.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel100.setText(" Home Page");
        jLabel100.setToolTipText("");
        jPanel101.add(jLabel100, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel100.add(jPanel101, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel98.add(jPanel100, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel102.setBackground(new java.awt.Color(255, 51, 0));
        jPanel102.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel101.setBackground(new java.awt.Color(255, 255, 255));
        jLabel101.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel101.setForeground(new java.awt.Color(255, 255, 255));
        jLabel101.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel101.setText(" Home Page");
        jLabel101.setToolTipText("");
        jPanel102.add(jLabel101, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel103.setBackground(new java.awt.Color(255, 51, 0));
        jPanel103.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel102.setBackground(new java.awt.Color(255, 255, 255));
        jLabel102.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel102.setForeground(new java.awt.Color(255, 255, 255));
        jLabel102.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel102.setText(" Home Page");
        jLabel102.setToolTipText("");
        jPanel103.add(jLabel102, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel102.add(jPanel103, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel104.setBackground(new java.awt.Color(255, 51, 0));
        jPanel104.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel103.setBackground(new java.awt.Color(255, 255, 255));
        jLabel103.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel103.setForeground(new java.awt.Color(255, 255, 255));
        jLabel103.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel103.setText(" Home Page");
        jLabel103.setToolTipText("");
        jPanel104.add(jLabel103, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel105.setBackground(new java.awt.Color(255, 51, 0));
        jPanel105.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel104.setBackground(new java.awt.Color(255, 255, 255));
        jLabel104.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel104.setForeground(new java.awt.Color(255, 255, 255));
        jLabel104.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel104.setText(" Home Page");
        jLabel104.setToolTipText("");
        jPanel105.add(jLabel104, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel104.add(jPanel105, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel102.add(jPanel104, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel98.add(jPanel102, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel90.add(jPanel98, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel9.add(jPanel90, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 210, 280, 55));

        jPanel106.setBackground(new java.awt.Color(51, 51, 51));
        jPanel106.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel105.setBackground(new java.awt.Color(255, 255, 255));
        jLabel105.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel105.setForeground(new java.awt.Color(153, 153, 153));
        jLabel105.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Read_Online_26px.png"))); // NOI18N
        jLabel105.setText("Manage Students");
        jLabel105.setToolTipText("");
        jLabel105.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel105MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel105MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel105MouseExited(evt);
            }
        });
        jPanel106.add(jLabel105, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 190, 60));

        jPanel107.setBackground(new java.awt.Color(255, 51, 0));
        jPanel107.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel106.setBackground(new java.awt.Color(255, 255, 255));
        jLabel106.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel106.setForeground(new java.awt.Color(255, 255, 255));
        jLabel106.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel106.setText(" Home Page");
        jLabel106.setToolTipText("");
        jPanel107.add(jLabel106, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel106.add(jPanel107, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel108.setBackground(new java.awt.Color(255, 51, 0));
        jPanel108.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel107.setBackground(new java.awt.Color(255, 255, 255));
        jLabel107.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel107.setForeground(new java.awt.Color(255, 255, 255));
        jLabel107.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel107.setText(" Home Page");
        jLabel107.setToolTipText("");
        jPanel108.add(jLabel107, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel109.setBackground(new java.awt.Color(255, 51, 0));
        jPanel109.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel108.setBackground(new java.awt.Color(255, 255, 255));
        jLabel108.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel108.setForeground(new java.awt.Color(255, 255, 255));
        jLabel108.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel108.setText(" Home Page");
        jLabel108.setToolTipText("");
        jPanel109.add(jLabel108, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel108.add(jPanel109, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel106.add(jPanel108, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel110.setBackground(new java.awt.Color(255, 51, 0));
        jPanel110.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel109.setBackground(new java.awt.Color(255, 255, 255));
        jLabel109.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel109.setForeground(new java.awt.Color(255, 255, 255));
        jLabel109.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel109.setText(" Home Page");
        jLabel109.setToolTipText("");
        jPanel110.add(jLabel109, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel111.setBackground(new java.awt.Color(255, 51, 0));
        jPanel111.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel110.setBackground(new java.awt.Color(255, 255, 255));
        jLabel110.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel110.setForeground(new java.awt.Color(255, 255, 255));
        jLabel110.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel110.setText(" Home Page");
        jLabel110.setToolTipText("");
        jPanel111.add(jLabel110, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel110.add(jPanel111, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel112.setBackground(new java.awt.Color(255, 51, 0));
        jPanel112.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel111.setBackground(new java.awt.Color(255, 255, 255));
        jLabel111.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel111.setForeground(new java.awt.Color(255, 255, 255));
        jLabel111.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel111.setText(" Home Page");
        jLabel111.setToolTipText("");
        jPanel112.add(jLabel111, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel113.setBackground(new java.awt.Color(255, 51, 0));
        jPanel113.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel112.setBackground(new java.awt.Color(255, 255, 255));
        jLabel112.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel112.setForeground(new java.awt.Color(255, 255, 255));
        jLabel112.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel112.setText(" Home Page");
        jLabel112.setToolTipText("");
        jPanel113.add(jLabel112, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel112.add(jPanel113, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel110.add(jPanel112, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel106.add(jPanel110, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel114.setBackground(new java.awt.Color(255, 51, 0));
        jPanel114.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel113.setBackground(new java.awt.Color(255, 255, 255));
        jLabel113.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel113.setForeground(new java.awt.Color(255, 255, 255));
        jLabel113.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel113.setText(" Home Page");
        jLabel113.setToolTipText("");
        jPanel114.add(jLabel113, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel115.setBackground(new java.awt.Color(255, 51, 0));
        jPanel115.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel114.setBackground(new java.awt.Color(255, 255, 255));
        jLabel114.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel114.setForeground(new java.awt.Color(255, 255, 255));
        jLabel114.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel114.setText(" Home Page");
        jLabel114.setToolTipText("");
        jPanel115.add(jLabel114, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel114.add(jPanel115, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel116.setBackground(new java.awt.Color(255, 51, 0));
        jPanel116.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel115.setBackground(new java.awt.Color(255, 255, 255));
        jLabel115.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel115.setForeground(new java.awt.Color(255, 255, 255));
        jLabel115.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel115.setText(" Home Page");
        jLabel115.setToolTipText("");
        jPanel116.add(jLabel115, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel117.setBackground(new java.awt.Color(255, 51, 0));
        jPanel117.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel116.setBackground(new java.awt.Color(255, 255, 255));
        jLabel116.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel116.setForeground(new java.awt.Color(255, 255, 255));
        jLabel116.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel116.setText(" Home Page");
        jLabel116.setToolTipText("");
        jPanel117.add(jLabel116, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel116.add(jPanel117, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel114.add(jPanel116, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel118.setBackground(new java.awt.Color(255, 51, 0));
        jPanel118.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel117.setBackground(new java.awt.Color(255, 255, 255));
        jLabel117.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel117.setForeground(new java.awt.Color(255, 255, 255));
        jLabel117.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel117.setText(" Home Page");
        jLabel117.setToolTipText("");
        jPanel118.add(jLabel117, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel119.setBackground(new java.awt.Color(255, 51, 0));
        jPanel119.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel118.setBackground(new java.awt.Color(255, 255, 255));
        jLabel118.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel118.setForeground(new java.awt.Color(255, 255, 255));
        jLabel118.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel118.setText(" Home Page");
        jLabel118.setToolTipText("");
        jPanel119.add(jLabel118, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel118.add(jPanel119, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel120.setBackground(new java.awt.Color(255, 51, 0));
        jPanel120.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel119.setBackground(new java.awt.Color(255, 255, 255));
        jLabel119.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel119.setForeground(new java.awt.Color(255, 255, 255));
        jLabel119.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel119.setText(" Home Page");
        jLabel119.setToolTipText("");
        jPanel120.add(jLabel119, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel121.setBackground(new java.awt.Color(255, 51, 0));
        jPanel121.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel120.setBackground(new java.awt.Color(255, 255, 255));
        jLabel120.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel120.setForeground(new java.awt.Color(255, 255, 255));
        jLabel120.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel120.setText(" Home Page");
        jLabel120.setToolTipText("");
        jPanel121.add(jLabel120, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel120.add(jPanel121, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel118.add(jPanel120, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel114.add(jPanel118, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel106.add(jPanel114, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel9.add(jPanel106, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 260, 280, 55));

        jPanel122.setBackground(new java.awt.Color(51, 51, 51));
        jPanel122.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel121.setBackground(new java.awt.Color(255, 255, 255));
        jLabel121.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel121.setForeground(new java.awt.Color(153, 153, 153));
        jLabel121.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Sell_26px.png"))); // NOI18N
        jLabel121.setText("Issue Book");
        jLabel121.setToolTipText("");
        jLabel121.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel121MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel121MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel121MouseExited(evt);
            }
        });
        jPanel122.add(jLabel121, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 190, 60));

        jPanel123.setBackground(new java.awt.Color(255, 51, 0));
        jPanel123.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel122.setBackground(new java.awt.Color(255, 255, 255));
        jLabel122.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel122.setForeground(new java.awt.Color(255, 255, 255));
        jLabel122.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel122.setText(" Home Page");
        jLabel122.setToolTipText("");
        jPanel123.add(jLabel122, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel122.add(jPanel123, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel124.setBackground(new java.awt.Color(255, 51, 0));
        jPanel124.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel123.setBackground(new java.awt.Color(255, 255, 255));
        jLabel123.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel123.setForeground(new java.awt.Color(255, 255, 255));
        jLabel123.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel123.setText(" Home Page");
        jLabel123.setToolTipText("");
        jPanel124.add(jLabel123, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel125.setBackground(new java.awt.Color(255, 51, 0));
        jPanel125.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel124.setBackground(new java.awt.Color(255, 255, 255));
        jLabel124.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel124.setForeground(new java.awt.Color(255, 255, 255));
        jLabel124.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel124.setText(" Home Page");
        jLabel124.setToolTipText("");
        jPanel125.add(jLabel124, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel124.add(jPanel125, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel122.add(jPanel124, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel126.setBackground(new java.awt.Color(255, 51, 0));
        jPanel126.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel125.setBackground(new java.awt.Color(255, 255, 255));
        jLabel125.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel125.setForeground(new java.awt.Color(255, 255, 255));
        jLabel125.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel125.setText(" Home Page");
        jLabel125.setToolTipText("");
        jPanel126.add(jLabel125, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel127.setBackground(new java.awt.Color(255, 51, 0));
        jPanel127.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel126.setBackground(new java.awt.Color(255, 255, 255));
        jLabel126.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel126.setForeground(new java.awt.Color(255, 255, 255));
        jLabel126.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel126.setText(" Home Page");
        jLabel126.setToolTipText("");
        jPanel127.add(jLabel126, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel126.add(jPanel127, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel128.setBackground(new java.awt.Color(255, 51, 0));
        jPanel128.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel127.setBackground(new java.awt.Color(255, 255, 255));
        jLabel127.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel127.setForeground(new java.awt.Color(255, 255, 255));
        jLabel127.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel127.setText(" Home Page");
        jLabel127.setToolTipText("");
        jPanel128.add(jLabel127, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel129.setBackground(new java.awt.Color(255, 51, 0));
        jPanel129.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel128.setBackground(new java.awt.Color(255, 255, 255));
        jLabel128.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel128.setForeground(new java.awt.Color(255, 255, 255));
        jLabel128.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel128.setText(" Home Page");
        jLabel128.setToolTipText("");
        jPanel129.add(jLabel128, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel128.add(jPanel129, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel126.add(jPanel128, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel122.add(jPanel126, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel130.setBackground(new java.awt.Color(255, 51, 0));
        jPanel130.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel129.setBackground(new java.awt.Color(255, 255, 255));
        jLabel129.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel129.setForeground(new java.awt.Color(255, 255, 255));
        jLabel129.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel129.setText(" Home Page");
        jLabel129.setToolTipText("");
        jPanel130.add(jLabel129, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel131.setBackground(new java.awt.Color(255, 51, 0));
        jPanel131.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel130.setBackground(new java.awt.Color(255, 255, 255));
        jLabel130.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel130.setForeground(new java.awt.Color(255, 255, 255));
        jLabel130.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel130.setText(" Home Page");
        jLabel130.setToolTipText("");
        jPanel131.add(jLabel130, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel130.add(jPanel131, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel132.setBackground(new java.awt.Color(255, 51, 0));
        jPanel132.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel131.setBackground(new java.awt.Color(255, 255, 255));
        jLabel131.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel131.setForeground(new java.awt.Color(255, 255, 255));
        jLabel131.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel131.setText(" Home Page");
        jLabel131.setToolTipText("");
        jPanel132.add(jLabel131, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel133.setBackground(new java.awt.Color(255, 51, 0));
        jPanel133.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel132.setBackground(new java.awt.Color(255, 255, 255));
        jLabel132.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel132.setForeground(new java.awt.Color(255, 255, 255));
        jLabel132.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel132.setText(" Home Page");
        jLabel132.setToolTipText("");
        jPanel133.add(jLabel132, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel132.add(jPanel133, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel130.add(jPanel132, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel134.setBackground(new java.awt.Color(255, 51, 0));
        jPanel134.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel133.setBackground(new java.awt.Color(255, 255, 255));
        jLabel133.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel133.setForeground(new java.awt.Color(255, 255, 255));
        jLabel133.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel133.setText(" Home Page");
        jLabel133.setToolTipText("");
        jPanel134.add(jLabel133, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel135.setBackground(new java.awt.Color(255, 51, 0));
        jPanel135.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel134.setBackground(new java.awt.Color(255, 255, 255));
        jLabel134.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel134.setForeground(new java.awt.Color(255, 255, 255));
        jLabel134.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel134.setText(" Home Page");
        jLabel134.setToolTipText("");
        jPanel135.add(jLabel134, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel134.add(jPanel135, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel136.setBackground(new java.awt.Color(255, 51, 0));
        jPanel136.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel135.setBackground(new java.awt.Color(255, 255, 255));
        jLabel135.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel135.setForeground(new java.awt.Color(255, 255, 255));
        jLabel135.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel135.setText(" Home Page");
        jLabel135.setToolTipText("");
        jPanel136.add(jLabel135, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel137.setBackground(new java.awt.Color(255, 51, 0));
        jPanel137.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel136.setBackground(new java.awt.Color(255, 255, 255));
        jLabel136.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel136.setForeground(new java.awt.Color(255, 255, 255));
        jLabel136.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel136.setText(" Home Page");
        jLabel136.setToolTipText("");
        jPanel137.add(jLabel136, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel136.add(jPanel137, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel134.add(jPanel136, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel130.add(jPanel134, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel122.add(jPanel130, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel9.add(jPanel122, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 310, 280, 55));

        jPanel138.setBackground(new java.awt.Color(51, 51, 51));
        jPanel138.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel137.setBackground(new java.awt.Color(255, 255, 255));
        jLabel137.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel137.setForeground(new java.awt.Color(153, 153, 153));
        jLabel137.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Return_Purchase_26px.png"))); // NOI18N
        jLabel137.setText("Return Book");
        jLabel137.setToolTipText("");
        jLabel137.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel137MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel137MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel137MouseExited(evt);
            }
        });
        jPanel138.add(jLabel137, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 190, 60));

        jPanel139.setBackground(new java.awt.Color(255, 51, 0));
        jPanel139.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel138.setBackground(new java.awt.Color(255, 255, 255));
        jLabel138.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel138.setForeground(new java.awt.Color(255, 255, 255));
        jLabel138.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel138.setText(" Home Page");
        jLabel138.setToolTipText("");
        jPanel139.add(jLabel138, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel138.add(jPanel139, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel140.setBackground(new java.awt.Color(255, 51, 0));
        jPanel140.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel139.setBackground(new java.awt.Color(255, 255, 255));
        jLabel139.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel139.setForeground(new java.awt.Color(255, 255, 255));
        jLabel139.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel139.setText(" Home Page");
        jLabel139.setToolTipText("");
        jPanel140.add(jLabel139, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel141.setBackground(new java.awt.Color(255, 51, 0));
        jPanel141.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel140.setBackground(new java.awt.Color(255, 255, 255));
        jLabel140.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel140.setForeground(new java.awt.Color(255, 255, 255));
        jLabel140.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel140.setText(" Home Page");
        jLabel140.setToolTipText("");
        jPanel141.add(jLabel140, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel140.add(jPanel141, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel138.add(jPanel140, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel142.setBackground(new java.awt.Color(255, 51, 0));
        jPanel142.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel141.setBackground(new java.awt.Color(255, 255, 255));
        jLabel141.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel141.setForeground(new java.awt.Color(255, 255, 255));
        jLabel141.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel141.setText(" Home Page");
        jLabel141.setToolTipText("");
        jPanel142.add(jLabel141, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel143.setBackground(new java.awt.Color(255, 51, 0));
        jPanel143.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel142.setBackground(new java.awt.Color(255, 255, 255));
        jLabel142.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel142.setForeground(new java.awt.Color(255, 255, 255));
        jLabel142.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel142.setText(" Home Page");
        jLabel142.setToolTipText("");
        jPanel143.add(jLabel142, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel142.add(jPanel143, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel144.setBackground(new java.awt.Color(255, 51, 0));
        jPanel144.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel143.setBackground(new java.awt.Color(255, 255, 255));
        jLabel143.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel143.setForeground(new java.awt.Color(255, 255, 255));
        jLabel143.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel143.setText(" Home Page");
        jLabel143.setToolTipText("");
        jPanel144.add(jLabel143, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel145.setBackground(new java.awt.Color(255, 51, 0));
        jPanel145.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel144.setBackground(new java.awt.Color(255, 255, 255));
        jLabel144.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel144.setForeground(new java.awt.Color(255, 255, 255));
        jLabel144.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel144.setText(" Home Page");
        jLabel144.setToolTipText("");
        jPanel145.add(jLabel144, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel144.add(jPanel145, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel142.add(jPanel144, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel138.add(jPanel142, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel146.setBackground(new java.awt.Color(255, 51, 0));
        jPanel146.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel145.setBackground(new java.awt.Color(255, 255, 255));
        jLabel145.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel145.setForeground(new java.awt.Color(255, 255, 255));
        jLabel145.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel145.setText(" Home Page");
        jLabel145.setToolTipText("");
        jPanel146.add(jLabel145, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel147.setBackground(new java.awt.Color(255, 51, 0));
        jPanel147.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel146.setBackground(new java.awt.Color(255, 255, 255));
        jLabel146.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel146.setForeground(new java.awt.Color(255, 255, 255));
        jLabel146.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel146.setText(" Home Page");
        jLabel146.setToolTipText("");
        jPanel147.add(jLabel146, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel146.add(jPanel147, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel148.setBackground(new java.awt.Color(255, 51, 0));
        jPanel148.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel147.setBackground(new java.awt.Color(255, 255, 255));
        jLabel147.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel147.setForeground(new java.awt.Color(255, 255, 255));
        jLabel147.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel147.setText(" Home Page");
        jLabel147.setToolTipText("");
        jPanel148.add(jLabel147, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel149.setBackground(new java.awt.Color(255, 51, 0));
        jPanel149.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel148.setBackground(new java.awt.Color(255, 255, 255));
        jLabel148.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel148.setForeground(new java.awt.Color(255, 255, 255));
        jLabel148.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel148.setText(" Home Page");
        jLabel148.setToolTipText("");
        jPanel149.add(jLabel148, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel148.add(jPanel149, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel146.add(jPanel148, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel150.setBackground(new java.awt.Color(255, 51, 0));
        jPanel150.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel149.setBackground(new java.awt.Color(255, 255, 255));
        jLabel149.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel149.setForeground(new java.awt.Color(255, 255, 255));
        jLabel149.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel149.setText(" Home Page");
        jLabel149.setToolTipText("");
        jPanel150.add(jLabel149, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel151.setBackground(new java.awt.Color(255, 51, 0));
        jPanel151.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel150.setBackground(new java.awt.Color(255, 255, 255));
        jLabel150.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel150.setForeground(new java.awt.Color(255, 255, 255));
        jLabel150.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel150.setText(" Home Page");
        jLabel150.setToolTipText("");
        jPanel151.add(jLabel150, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel150.add(jPanel151, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel152.setBackground(new java.awt.Color(255, 51, 0));
        jPanel152.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel151.setBackground(new java.awt.Color(255, 255, 255));
        jLabel151.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel151.setForeground(new java.awt.Color(255, 255, 255));
        jLabel151.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel151.setText(" Home Page");
        jLabel151.setToolTipText("");
        jPanel152.add(jLabel151, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel153.setBackground(new java.awt.Color(255, 51, 0));
        jPanel153.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel152.setBackground(new java.awt.Color(255, 255, 255));
        jLabel152.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel152.setForeground(new java.awt.Color(255, 255, 255));
        jLabel152.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel152.setText(" Home Page");
        jLabel152.setToolTipText("");
        jPanel153.add(jLabel152, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel152.add(jPanel153, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel150.add(jPanel152, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel146.add(jPanel150, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel138.add(jPanel146, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel9.add(jPanel138, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 360, 280, 55));

        jPanel58.setBackground(new java.awt.Color(102, 102, 255));
        jPanel58.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel57.setBackground(new java.awt.Color(255, 255, 255));
        jLabel57.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel57.setForeground(new java.awt.Color(255, 255, 255));
        jLabel57.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Exit_26px_2.png"))); // NOI18N
        jLabel57.setText("Logout");
        jLabel57.setToolTipText("");
        jLabel57.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel57MouseClicked(evt);
            }
        });
        jPanel58.add(jLabel57, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 220, 60));

        jPanel59.setBackground(new java.awt.Color(255, 51, 0));
        jPanel59.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel58.setBackground(new java.awt.Color(255, 255, 255));
        jLabel58.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel58.setForeground(new java.awt.Color(255, 255, 255));
        jLabel58.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel58.setText(" Home Page");
        jLabel58.setToolTipText("");
        jPanel59.add(jLabel58, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel58.add(jPanel59, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel60.setBackground(new java.awt.Color(255, 51, 0));
        jPanel60.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel59.setBackground(new java.awt.Color(255, 255, 255));
        jLabel59.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel59.setForeground(new java.awt.Color(255, 255, 255));
        jLabel59.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel59.setText(" Home Page");
        jLabel59.setToolTipText("");
        jPanel60.add(jLabel59, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel61.setBackground(new java.awt.Color(255, 51, 0));
        jPanel61.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel60.setBackground(new java.awt.Color(255, 255, 255));
        jLabel60.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel60.setForeground(new java.awt.Color(255, 255, 255));
        jLabel60.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel60.setText(" Home Page");
        jLabel60.setToolTipText("");
        jPanel61.add(jLabel60, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel60.add(jPanel61, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel58.add(jPanel60, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel62.setBackground(new java.awt.Color(255, 51, 0));
        jPanel62.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel61.setBackground(new java.awt.Color(255, 255, 255));
        jLabel61.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel61.setForeground(new java.awt.Color(255, 255, 255));
        jLabel61.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel61.setText(" Home Page");
        jLabel61.setToolTipText("");
        jPanel62.add(jLabel61, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel63.setBackground(new java.awt.Color(255, 51, 0));
        jPanel63.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel62.setBackground(new java.awt.Color(255, 255, 255));
        jLabel62.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel62.setForeground(new java.awt.Color(255, 255, 255));
        jLabel62.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel62.setText(" Home Page");
        jLabel62.setToolTipText("");
        jPanel63.add(jLabel62, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel62.add(jPanel63, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel64.setBackground(new java.awt.Color(255, 51, 0));
        jPanel64.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel63.setBackground(new java.awt.Color(255, 255, 255));
        jLabel63.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel63.setForeground(new java.awt.Color(255, 255, 255));
        jLabel63.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel63.setText(" Home Page");
        jLabel63.setToolTipText("");
        jPanel64.add(jLabel63, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel65.setBackground(new java.awt.Color(255, 51, 0));
        jPanel65.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel64.setBackground(new java.awt.Color(255, 255, 255));
        jLabel64.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel64.setForeground(new java.awt.Color(255, 255, 255));
        jLabel64.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel64.setText(" Home Page");
        jLabel64.setToolTipText("");
        jPanel65.add(jLabel64, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel64.add(jPanel65, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel62.add(jPanel64, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel58.add(jPanel62, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel66.setBackground(new java.awt.Color(255, 51, 0));
        jPanel66.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel65.setBackground(new java.awt.Color(255, 255, 255));
        jLabel65.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel65.setForeground(new java.awt.Color(255, 255, 255));
        jLabel65.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel65.setText(" Home Page");
        jLabel65.setToolTipText("");
        jPanel66.add(jLabel65, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel67.setBackground(new java.awt.Color(255, 51, 0));
        jPanel67.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel66.setBackground(new java.awt.Color(255, 255, 255));
        jLabel66.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel66.setForeground(new java.awt.Color(255, 255, 255));
        jLabel66.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel66.setText(" Home Page");
        jLabel66.setToolTipText("");
        jPanel67.add(jLabel66, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel66.add(jPanel67, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel68.setBackground(new java.awt.Color(255, 51, 0));
        jPanel68.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel67.setBackground(new java.awt.Color(255, 255, 255));
        jLabel67.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel67.setForeground(new java.awt.Color(255, 255, 255));
        jLabel67.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel67.setText(" Home Page");
        jLabel67.setToolTipText("");
        jPanel68.add(jLabel67, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel69.setBackground(new java.awt.Color(255, 51, 0));
        jPanel69.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel68.setBackground(new java.awt.Color(255, 255, 255));
        jLabel68.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel68.setForeground(new java.awt.Color(255, 255, 255));
        jLabel68.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel68.setText(" Home Page");
        jLabel68.setToolTipText("");
        jPanel69.add(jLabel68, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel68.add(jPanel69, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel66.add(jPanel68, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel70.setBackground(new java.awt.Color(255, 51, 0));
        jPanel70.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel69.setBackground(new java.awt.Color(255, 255, 255));
        jLabel69.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel69.setForeground(new java.awt.Color(255, 255, 255));
        jLabel69.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel69.setText(" Home Page");
        jLabel69.setToolTipText("");
        jPanel70.add(jLabel69, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel71.setBackground(new java.awt.Color(255, 51, 0));
        jPanel71.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel70.setBackground(new java.awt.Color(255, 255, 255));
        jLabel70.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel70.setForeground(new java.awt.Color(255, 255, 255));
        jLabel70.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel70.setText(" Home Page");
        jLabel70.setToolTipText("");
        jPanel71.add(jLabel70, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel70.add(jPanel71, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel72.setBackground(new java.awt.Color(255, 51, 0));
        jPanel72.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel71.setBackground(new java.awt.Color(255, 255, 255));
        jLabel71.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel71.setForeground(new java.awt.Color(255, 255, 255));
        jLabel71.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel71.setText(" Home Page");
        jLabel71.setToolTipText("");
        jPanel72.add(jLabel71, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel73.setBackground(new java.awt.Color(255, 51, 0));
        jPanel73.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel72.setBackground(new java.awt.Color(255, 255, 255));
        jLabel72.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel72.setForeground(new java.awt.Color(255, 255, 255));
        jLabel72.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel72.setText(" Home Page");
        jLabel72.setToolTipText("");
        jPanel73.add(jLabel72, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel72.add(jPanel73, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel70.add(jPanel72, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel66.add(jPanel70, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel58.add(jPanel66, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel9.add(jPanel58, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 560, 280, 55));

        jPanel170.setBackground(new java.awt.Color(51, 51, 51));
        jPanel170.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel169.setBackground(new java.awt.Color(255, 255, 255));
        jLabel169.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel169.setForeground(new java.awt.Color(153, 153, 153));
        jLabel169.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_View_Details_26px.png"))); // NOI18N
        jLabel169.setText("View Records");
        jLabel169.setToolTipText("");
        jLabel169.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel169MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel169MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel169MouseExited(evt);
            }
        });
        jPanel170.add(jLabel169, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 190, 60));

        jPanel171.setBackground(new java.awt.Color(255, 51, 0));
        jPanel171.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel170.setBackground(new java.awt.Color(255, 255, 255));
        jLabel170.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel170.setForeground(new java.awt.Color(255, 255, 255));
        jLabel170.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel170.setText(" Home Page");
        jLabel170.setToolTipText("");
        jPanel171.add(jLabel170, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel170.add(jPanel171, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel172.setBackground(new java.awt.Color(255, 51, 0));
        jPanel172.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel171.setBackground(new java.awt.Color(255, 255, 255));
        jLabel171.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel171.setForeground(new java.awt.Color(255, 255, 255));
        jLabel171.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel171.setText(" Home Page");
        jLabel171.setToolTipText("");
        jPanel172.add(jLabel171, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel173.setBackground(new java.awt.Color(255, 51, 0));
        jPanel173.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel172.setBackground(new java.awt.Color(255, 255, 255));
        jLabel172.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel172.setForeground(new java.awt.Color(255, 255, 255));
        jLabel172.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel172.setText(" Home Page");
        jLabel172.setToolTipText("");
        jPanel173.add(jLabel172, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel172.add(jPanel173, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel170.add(jPanel172, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel174.setBackground(new java.awt.Color(255, 51, 0));
        jPanel174.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel173.setBackground(new java.awt.Color(255, 255, 255));
        jLabel173.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel173.setForeground(new java.awt.Color(255, 255, 255));
        jLabel173.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel173.setText(" Home Page");
        jLabel173.setToolTipText("");
        jPanel174.add(jLabel173, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel175.setBackground(new java.awt.Color(255, 51, 0));
        jPanel175.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel174.setBackground(new java.awt.Color(255, 255, 255));
        jLabel174.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel174.setForeground(new java.awt.Color(255, 255, 255));
        jLabel174.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel174.setText(" Home Page");
        jLabel174.setToolTipText("");
        jPanel175.add(jLabel174, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel174.add(jPanel175, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel176.setBackground(new java.awt.Color(255, 51, 0));
        jPanel176.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel175.setBackground(new java.awt.Color(255, 255, 255));
        jLabel175.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel175.setForeground(new java.awt.Color(255, 255, 255));
        jLabel175.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel175.setText(" Home Page");
        jLabel175.setToolTipText("");
        jPanel176.add(jLabel175, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel177.setBackground(new java.awt.Color(255, 51, 0));
        jPanel177.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel176.setBackground(new java.awt.Color(255, 255, 255));
        jLabel176.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel176.setForeground(new java.awt.Color(255, 255, 255));
        jLabel176.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel176.setText(" Home Page");
        jLabel176.setToolTipText("");
        jPanel177.add(jLabel176, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel176.add(jPanel177, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel174.add(jPanel176, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel170.add(jPanel174, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel178.setBackground(new java.awt.Color(255, 51, 0));
        jPanel178.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel177.setBackground(new java.awt.Color(255, 255, 255));
        jLabel177.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel177.setForeground(new java.awt.Color(255, 255, 255));
        jLabel177.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel177.setText(" Home Page");
        jLabel177.setToolTipText("");
        jPanel178.add(jLabel177, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel179.setBackground(new java.awt.Color(255, 51, 0));
        jPanel179.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel178.setBackground(new java.awt.Color(255, 255, 255));
        jLabel178.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel178.setForeground(new java.awt.Color(255, 255, 255));
        jLabel178.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel178.setText(" Home Page");
        jLabel178.setToolTipText("");
        jPanel179.add(jLabel178, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel178.add(jPanel179, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel180.setBackground(new java.awt.Color(255, 51, 0));
        jPanel180.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel179.setBackground(new java.awt.Color(255, 255, 255));
        jLabel179.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel179.setForeground(new java.awt.Color(255, 255, 255));
        jLabel179.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel179.setText(" Home Page");
        jLabel179.setToolTipText("");
        jPanel180.add(jLabel179, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel181.setBackground(new java.awt.Color(255, 51, 0));
        jPanel181.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel180.setBackground(new java.awt.Color(255, 255, 255));
        jLabel180.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel180.setForeground(new java.awt.Color(255, 255, 255));
        jLabel180.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel180.setText(" Home Page");
        jLabel180.setToolTipText("");
        jPanel181.add(jLabel180, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel180.add(jPanel181, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel178.add(jPanel180, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel182.setBackground(new java.awt.Color(255, 51, 0));
        jPanel182.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel181.setBackground(new java.awt.Color(255, 255, 255));
        jLabel181.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel181.setForeground(new java.awt.Color(255, 255, 255));
        jLabel181.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel181.setText(" Home Page");
        jLabel181.setToolTipText("");
        jPanel182.add(jLabel181, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel183.setBackground(new java.awt.Color(255, 51, 0));
        jPanel183.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel182.setBackground(new java.awt.Color(255, 255, 255));
        jLabel182.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel182.setForeground(new java.awt.Color(255, 255, 255));
        jLabel182.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel182.setText(" Home Page");
        jLabel182.setToolTipText("");
        jPanel183.add(jLabel182, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel182.add(jPanel183, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel184.setBackground(new java.awt.Color(255, 51, 0));
        jPanel184.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel183.setBackground(new java.awt.Color(255, 255, 255));
        jLabel183.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel183.setForeground(new java.awt.Color(255, 255, 255));
        jLabel183.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel183.setText(" Home Page");
        jLabel183.setToolTipText("");
        jPanel184.add(jLabel183, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel185.setBackground(new java.awt.Color(255, 51, 0));
        jPanel185.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel184.setBackground(new java.awt.Color(255, 255, 255));
        jLabel184.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel184.setForeground(new java.awt.Color(255, 255, 255));
        jLabel184.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel184.setText(" Home Page");
        jLabel184.setToolTipText("");
        jPanel185.add(jLabel184, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel184.add(jPanel185, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel182.add(jPanel184, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel178.add(jPanel182, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel170.add(jPanel178, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel186.setBackground(new java.awt.Color(51, 51, 51));
        jPanel186.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel185.setBackground(new java.awt.Color(255, 255, 255));
        jLabel185.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel185.setForeground(new java.awt.Color(255, 255, 255));
        jLabel185.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Library_26px_1.png"))); // NOI18N
        jLabel185.setText(" LMS Dashboard");
        jLabel185.setToolTipText("");
        jPanel186.add(jLabel185, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 190, 60));

        jPanel187.setBackground(new java.awt.Color(255, 51, 0));
        jPanel187.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel186.setBackground(new java.awt.Color(255, 255, 255));
        jLabel186.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel186.setForeground(new java.awt.Color(255, 255, 255));
        jLabel186.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel186.setText(" Home Page");
        jLabel186.setToolTipText("");
        jPanel187.add(jLabel186, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel186.add(jPanel187, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel188.setBackground(new java.awt.Color(255, 51, 0));
        jPanel188.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel187.setBackground(new java.awt.Color(255, 255, 255));
        jLabel187.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel187.setForeground(new java.awt.Color(255, 255, 255));
        jLabel187.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel187.setText(" Home Page");
        jLabel187.setToolTipText("");
        jPanel188.add(jLabel187, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel189.setBackground(new java.awt.Color(255, 51, 0));
        jPanel189.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel188.setBackground(new java.awt.Color(255, 255, 255));
        jLabel188.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel188.setForeground(new java.awt.Color(255, 255, 255));
        jLabel188.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel188.setText(" Home Page");
        jLabel188.setToolTipText("");
        jPanel189.add(jLabel188, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel188.add(jPanel189, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel186.add(jPanel188, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel190.setBackground(new java.awt.Color(255, 51, 0));
        jPanel190.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel189.setBackground(new java.awt.Color(255, 255, 255));
        jLabel189.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel189.setForeground(new java.awt.Color(255, 255, 255));
        jLabel189.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel189.setText(" Home Page");
        jLabel189.setToolTipText("");
        jPanel190.add(jLabel189, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel191.setBackground(new java.awt.Color(255, 51, 0));
        jPanel191.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel190.setBackground(new java.awt.Color(255, 255, 255));
        jLabel190.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel190.setForeground(new java.awt.Color(255, 255, 255));
        jLabel190.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel190.setText(" Home Page");
        jLabel190.setToolTipText("");
        jPanel191.add(jLabel190, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel190.add(jPanel191, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel192.setBackground(new java.awt.Color(255, 51, 0));
        jPanel192.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel191.setBackground(new java.awt.Color(255, 255, 255));
        jLabel191.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel191.setForeground(new java.awt.Color(255, 255, 255));
        jLabel191.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel191.setText(" Home Page");
        jLabel191.setToolTipText("");
        jPanel192.add(jLabel191, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel193.setBackground(new java.awt.Color(255, 51, 0));
        jPanel193.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel192.setBackground(new java.awt.Color(255, 255, 255));
        jLabel192.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel192.setForeground(new java.awt.Color(255, 255, 255));
        jLabel192.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel192.setText(" Home Page");
        jLabel192.setToolTipText("");
        jPanel193.add(jLabel192, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel192.add(jPanel193, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel190.add(jPanel192, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel186.add(jPanel190, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel194.setBackground(new java.awt.Color(255, 51, 0));
        jPanel194.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel193.setBackground(new java.awt.Color(255, 255, 255));
        jLabel193.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel193.setForeground(new java.awt.Color(255, 255, 255));
        jLabel193.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel193.setText(" Home Page");
        jLabel193.setToolTipText("");
        jPanel194.add(jLabel193, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel195.setBackground(new java.awt.Color(255, 51, 0));
        jPanel195.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel194.setBackground(new java.awt.Color(255, 255, 255));
        jLabel194.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel194.setForeground(new java.awt.Color(255, 255, 255));
        jLabel194.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel194.setText(" Home Page");
        jLabel194.setToolTipText("");
        jPanel195.add(jLabel194, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel194.add(jPanel195, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel196.setBackground(new java.awt.Color(255, 51, 0));
        jPanel196.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel195.setBackground(new java.awt.Color(255, 255, 255));
        jLabel195.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel195.setForeground(new java.awt.Color(255, 255, 255));
        jLabel195.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel195.setText(" Home Page");
        jLabel195.setToolTipText("");
        jPanel196.add(jLabel195, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel197.setBackground(new java.awt.Color(255, 51, 0));
        jPanel197.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel196.setBackground(new java.awt.Color(255, 255, 255));
        jLabel196.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel196.setForeground(new java.awt.Color(255, 255, 255));
        jLabel196.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel196.setText(" Home Page");
        jLabel196.setToolTipText("");
        jPanel197.add(jLabel196, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel196.add(jPanel197, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel194.add(jPanel196, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel198.setBackground(new java.awt.Color(255, 51, 0));
        jPanel198.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel197.setBackground(new java.awt.Color(255, 255, 255));
        jLabel197.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel197.setForeground(new java.awt.Color(255, 255, 255));
        jLabel197.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel197.setText(" Home Page");
        jLabel197.setToolTipText("");
        jPanel198.add(jLabel197, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel199.setBackground(new java.awt.Color(255, 51, 0));
        jPanel199.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel198.setBackground(new java.awt.Color(255, 255, 255));
        jLabel198.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel198.setForeground(new java.awt.Color(255, 255, 255));
        jLabel198.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel198.setText(" Home Page");
        jLabel198.setToolTipText("");
        jPanel199.add(jLabel198, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel198.add(jPanel199, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel200.setBackground(new java.awt.Color(255, 51, 0));
        jPanel200.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel199.setBackground(new java.awt.Color(255, 255, 255));
        jLabel199.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel199.setForeground(new java.awt.Color(255, 255, 255));
        jLabel199.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel199.setText(" Home Page");
        jLabel199.setToolTipText("");
        jPanel200.add(jLabel199, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel201.setBackground(new java.awt.Color(255, 51, 0));
        jPanel201.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel200.setBackground(new java.awt.Color(255, 255, 255));
        jLabel200.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel200.setForeground(new java.awt.Color(255, 255, 255));
        jLabel200.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel200.setText(" Home Page");
        jLabel200.setToolTipText("");
        jPanel201.add(jLabel200, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel200.add(jPanel201, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel198.add(jPanel200, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel194.add(jPanel198, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel186.add(jPanel194, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel170.add(jPanel186, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 430, 280, 55));

        jPanel9.add(jPanel170, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 410, 280, 55));

        jPanel154.setBackground(new java.awt.Color(51, 51, 51));
        jPanel154.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel153.setBackground(new java.awt.Color(255, 255, 255));
        jLabel153.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel153.setForeground(new java.awt.Color(153, 153, 153));
        jLabel153.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Conference_26px.png"))); // NOI18N
        jLabel153.setText("Defaulter List");
        jLabel153.setToolTipText("");
        jLabel153.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel153MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel153MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel153MouseExited(evt);
            }
        });
        jPanel154.add(jLabel153, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 220, 60));

        jPanel155.setBackground(new java.awt.Color(255, 51, 0));
        jPanel155.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel154.setBackground(new java.awt.Color(255, 255, 255));
        jLabel154.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel154.setForeground(new java.awt.Color(255, 255, 255));
        jLabel154.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel154.setText(" Home Page");
        jLabel154.setToolTipText("");
        jPanel155.add(jLabel154, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel154.add(jPanel155, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel156.setBackground(new java.awt.Color(255, 51, 0));
        jPanel156.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel155.setBackground(new java.awt.Color(255, 255, 255));
        jLabel155.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel155.setForeground(new java.awt.Color(255, 255, 255));
        jLabel155.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel155.setText(" Home Page");
        jLabel155.setToolTipText("");
        jPanel156.add(jLabel155, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel157.setBackground(new java.awt.Color(255, 51, 0));
        jPanel157.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel156.setBackground(new java.awt.Color(255, 255, 255));
        jLabel156.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel156.setForeground(new java.awt.Color(255, 255, 255));
        jLabel156.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel156.setText(" Home Page");
        jLabel156.setToolTipText("");
        jPanel157.add(jLabel156, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel156.add(jPanel157, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel154.add(jPanel156, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel158.setBackground(new java.awt.Color(255, 51, 0));
        jPanel158.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel157.setBackground(new java.awt.Color(255, 255, 255));
        jLabel157.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel157.setForeground(new java.awt.Color(255, 255, 255));
        jLabel157.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel157.setText(" Home Page");
        jLabel157.setToolTipText("");
        jPanel158.add(jLabel157, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel159.setBackground(new java.awt.Color(255, 51, 0));
        jPanel159.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel158.setBackground(new java.awt.Color(255, 255, 255));
        jLabel158.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel158.setForeground(new java.awt.Color(255, 255, 255));
        jLabel158.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel158.setText(" Home Page");
        jLabel158.setToolTipText("");
        jPanel159.add(jLabel158, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel158.add(jPanel159, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel160.setBackground(new java.awt.Color(255, 51, 0));
        jPanel160.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel159.setBackground(new java.awt.Color(255, 255, 255));
        jLabel159.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel159.setForeground(new java.awt.Color(255, 255, 255));
        jLabel159.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel159.setText(" Home Page");
        jLabel159.setToolTipText("");
        jPanel160.add(jLabel159, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel161.setBackground(new java.awt.Color(255, 51, 0));
        jPanel161.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel160.setBackground(new java.awt.Color(255, 255, 255));
        jLabel160.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel160.setForeground(new java.awt.Color(255, 255, 255));
        jLabel160.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel160.setText(" Home Page");
        jLabel160.setToolTipText("");
        jPanel161.add(jLabel160, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel160.add(jPanel161, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel158.add(jPanel160, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel154.add(jPanel158, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel162.setBackground(new java.awt.Color(255, 51, 0));
        jPanel162.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel161.setBackground(new java.awt.Color(255, 255, 255));
        jLabel161.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel161.setForeground(new java.awt.Color(255, 255, 255));
        jLabel161.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel161.setText(" Home Page");
        jLabel161.setToolTipText("");
        jPanel162.add(jLabel161, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel163.setBackground(new java.awt.Color(255, 51, 0));
        jPanel163.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel162.setBackground(new java.awt.Color(255, 255, 255));
        jLabel162.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel162.setForeground(new java.awt.Color(255, 255, 255));
        jLabel162.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel162.setText(" Home Page");
        jLabel162.setToolTipText("");
        jPanel163.add(jLabel162, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel162.add(jPanel163, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel164.setBackground(new java.awt.Color(255, 51, 0));
        jPanel164.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel163.setBackground(new java.awt.Color(255, 255, 255));
        jLabel163.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel163.setForeground(new java.awt.Color(255, 255, 255));
        jLabel163.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel163.setText(" Home Page");
        jLabel163.setToolTipText("");
        jPanel164.add(jLabel163, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel165.setBackground(new java.awt.Color(255, 51, 0));
        jPanel165.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel164.setBackground(new java.awt.Color(255, 255, 255));
        jLabel164.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel164.setForeground(new java.awt.Color(255, 255, 255));
        jLabel164.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel164.setText(" Home Page");
        jLabel164.setToolTipText("");
        jPanel165.add(jLabel164, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel164.add(jPanel165, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel162.add(jPanel164, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel166.setBackground(new java.awt.Color(255, 51, 0));
        jPanel166.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel165.setBackground(new java.awt.Color(255, 255, 255));
        jLabel165.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel165.setForeground(new java.awt.Color(255, 255, 255));
        jLabel165.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel165.setText(" Home Page");
        jLabel165.setToolTipText("");
        jPanel166.add(jLabel165, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel167.setBackground(new java.awt.Color(255, 51, 0));
        jPanel167.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel166.setBackground(new java.awt.Color(255, 255, 255));
        jLabel166.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel166.setForeground(new java.awt.Color(255, 255, 255));
        jLabel166.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel166.setText(" Home Page");
        jLabel166.setToolTipText("");
        jPanel167.add(jLabel166, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel166.add(jPanel167, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel168.setBackground(new java.awt.Color(255, 51, 0));
        jPanel168.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel167.setBackground(new java.awt.Color(255, 255, 255));
        jLabel167.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel167.setForeground(new java.awt.Color(255, 255, 255));
        jLabel167.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel167.setText(" Home Page");
        jLabel167.setToolTipText("");
        jPanel168.add(jLabel167, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel169.setBackground(new java.awt.Color(255, 51, 0));
        jPanel169.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel168.setBackground(new java.awt.Color(255, 255, 255));
        jLabel168.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel168.setForeground(new java.awt.Color(255, 255, 255));
        jLabel168.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel168.setText(" Home Page");
        jLabel168.setToolTipText("");
        jPanel169.add(jLabel168, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel168.add(jPanel169, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel166.add(jPanel168, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel162.add(jPanel166, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel154.add(jPanel162, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel9.add(jPanel154, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 510, 280, 55));

        jPanel202.setBackground(new java.awt.Color(51, 51, 51));
        jPanel202.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel201.setBackground(new java.awt.Color(255, 255, 255));
        jLabel201.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel201.setForeground(new java.awt.Color(153, 153, 153));
        jLabel201.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Books_26px.png"))); // NOI18N
        jLabel201.setText("View Issued Books");
        jLabel201.setToolTipText("");
        jLabel201.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel201MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel201MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel201MouseExited(evt);
            }
        });
        jPanel202.add(jLabel201, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 220, 60));

        jPanel203.setBackground(new java.awt.Color(255, 51, 0));
        jPanel203.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel202.setBackground(new java.awt.Color(255, 255, 255));
        jLabel202.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel202.setForeground(new java.awt.Color(255, 255, 255));
        jLabel202.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel202.setText(" Home Page");
        jLabel202.setToolTipText("");
        jPanel203.add(jLabel202, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel202.add(jPanel203, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel204.setBackground(new java.awt.Color(255, 51, 0));
        jPanel204.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel203.setBackground(new java.awt.Color(255, 255, 255));
        jLabel203.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel203.setForeground(new java.awt.Color(255, 255, 255));
        jLabel203.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel203.setText(" Home Page");
        jLabel203.setToolTipText("");
        jPanel204.add(jLabel203, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel205.setBackground(new java.awt.Color(255, 51, 0));
        jPanel205.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel204.setBackground(new java.awt.Color(255, 255, 255));
        jLabel204.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel204.setForeground(new java.awt.Color(255, 255, 255));
        jLabel204.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel204.setText(" Home Page");
        jLabel204.setToolTipText("");
        jPanel205.add(jLabel204, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel204.add(jPanel205, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel202.add(jPanel204, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel206.setBackground(new java.awt.Color(255, 51, 0));
        jPanel206.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel205.setBackground(new java.awt.Color(255, 255, 255));
        jLabel205.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel205.setForeground(new java.awt.Color(255, 255, 255));
        jLabel205.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel205.setText(" Home Page");
        jLabel205.setToolTipText("");
        jPanel206.add(jLabel205, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel207.setBackground(new java.awt.Color(255, 51, 0));
        jPanel207.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel206.setBackground(new java.awt.Color(255, 255, 255));
        jLabel206.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel206.setForeground(new java.awt.Color(255, 255, 255));
        jLabel206.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel206.setText(" Home Page");
        jLabel206.setToolTipText("");
        jPanel207.add(jLabel206, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel206.add(jPanel207, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel208.setBackground(new java.awt.Color(255, 51, 0));
        jPanel208.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel207.setBackground(new java.awt.Color(255, 255, 255));
        jLabel207.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel207.setForeground(new java.awt.Color(255, 255, 255));
        jLabel207.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel207.setText(" Home Page");
        jLabel207.setToolTipText("");
        jPanel208.add(jLabel207, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel209.setBackground(new java.awt.Color(255, 51, 0));
        jPanel209.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel208.setBackground(new java.awt.Color(255, 255, 255));
        jLabel208.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel208.setForeground(new java.awt.Color(255, 255, 255));
        jLabel208.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel208.setText(" Home Page");
        jLabel208.setToolTipText("");
        jPanel209.add(jLabel208, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel208.add(jPanel209, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel206.add(jPanel208, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel202.add(jPanel206, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel210.setBackground(new java.awt.Color(255, 51, 0));
        jPanel210.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel209.setBackground(new java.awt.Color(255, 255, 255));
        jLabel209.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel209.setForeground(new java.awt.Color(255, 255, 255));
        jLabel209.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel209.setText(" Home Page");
        jLabel209.setToolTipText("");
        jPanel210.add(jLabel209, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel211.setBackground(new java.awt.Color(255, 51, 0));
        jPanel211.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel210.setBackground(new java.awt.Color(255, 255, 255));
        jLabel210.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel210.setForeground(new java.awt.Color(255, 255, 255));
        jLabel210.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel210.setText(" Home Page");
        jLabel210.setToolTipText("");
        jPanel211.add(jLabel210, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel210.add(jPanel211, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel212.setBackground(new java.awt.Color(255, 51, 0));
        jPanel212.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel211.setBackground(new java.awt.Color(255, 255, 255));
        jLabel211.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel211.setForeground(new java.awt.Color(255, 255, 255));
        jLabel211.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel211.setText(" Home Page");
        jLabel211.setToolTipText("");
        jPanel212.add(jLabel211, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel213.setBackground(new java.awt.Color(255, 51, 0));
        jPanel213.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel212.setBackground(new java.awt.Color(255, 255, 255));
        jLabel212.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel212.setForeground(new java.awt.Color(255, 255, 255));
        jLabel212.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel212.setText(" Home Page");
        jLabel212.setToolTipText("");
        jPanel213.add(jLabel212, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel212.add(jPanel213, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel210.add(jPanel212, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel214.setBackground(new java.awt.Color(255, 51, 0));
        jPanel214.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel213.setBackground(new java.awt.Color(255, 255, 255));
        jLabel213.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel213.setForeground(new java.awt.Color(255, 255, 255));
        jLabel213.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel213.setText(" Home Page");
        jLabel213.setToolTipText("");
        jPanel214.add(jLabel213, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel215.setBackground(new java.awt.Color(255, 51, 0));
        jPanel215.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel214.setBackground(new java.awt.Color(255, 255, 255));
        jLabel214.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel214.setForeground(new java.awt.Color(255, 255, 255));
        jLabel214.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel214.setText(" Home Page");
        jLabel214.setToolTipText("");
        jPanel215.add(jLabel214, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel214.add(jPanel215, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel216.setBackground(new java.awt.Color(255, 51, 0));
        jPanel216.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel215.setBackground(new java.awt.Color(255, 255, 255));
        jLabel215.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel215.setForeground(new java.awt.Color(255, 255, 255));
        jLabel215.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel215.setText(" Home Page");
        jLabel215.setToolTipText("");
        jPanel216.add(jLabel215, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel217.setBackground(new java.awt.Color(255, 51, 0));
        jPanel217.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel216.setBackground(new java.awt.Color(255, 255, 255));
        jLabel216.setFont(new java.awt.Font("Kannada MN", 1, 18)); // NOI18N
        jLabel216.setForeground(new java.awt.Color(255, 255, 255));
        jLabel216.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Home_26px_2.png"))); // NOI18N
        jLabel216.setText(" Home Page");
        jLabel216.setToolTipText("");
        jPanel217.add(jLabel216, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 150, 60));

        jPanel216.add(jPanel217, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel214.add(jPanel216, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel210.add(jPanel214, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel202.add(jPanel210, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 280, 55));

        jPanel9.add(jPanel202, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 460, 280, 55));

        getContentPane().add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 280, 730));

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel11.add(jPanel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 5, -1, -1));

        jPanel13.setBackground(new java.awt.Color(204, 204, 204));
        jPanel13.setBorder(javax.swing.BorderFactory.createMatteBorder(15, 0, 0, 0, new java.awt.Color(255, 0, 51)));
        jPanel13.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        bookscard.setFont(new java.awt.Font("Gurmukhi MN", 0, 36)); // NOI18N
        bookscard.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Book_Shelf_50px.png"))); // NOI18N
        bookscard.setText("10");
        jPanel13.add(bookscard, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, 140, -1));

        jPanel11.add(jPanel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 50, 190, 100));

        jLabel7.setFont(new java.awt.Font("Gujarati Sangam MN", 1, 12)); // NOI18N
        jPanel11.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 200, 100, -1));

        jPanel14.setBackground(new java.awt.Color(204, 204, 204));
        jPanel14.setBorder(javax.swing.BorderFactory.createMatteBorder(15, 0, 0, 0, new java.awt.Color(102, 102, 255)));
        jPanel14.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        studentscard.setFont(new java.awt.Font("Gurmukhi MN", 0, 36)); // NOI18N
        studentscard.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_People_50px.png"))); // NOI18N
        studentscard.setText("10");
        jPanel14.add(studentscard, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, 140, -1));

        jPanel11.add(jPanel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 50, 190, 100));

        jLabel9.setFont(new java.awt.Font("Gujarati Sangam MN", 1, 12)); // NOI18N
        jLabel9.setText("No of Students");
        jPanel11.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 20, 100, -1));

        jLabel11.setFont(new java.awt.Font("Gujarati Sangam MN", 1, 12)); // NOI18N
        jLabel11.setText("Issued Books");
        jPanel11.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 20, 100, -1));

        jPanel15.setBackground(new java.awt.Color(204, 204, 204));
        jPanel15.setBorder(javax.swing.BorderFactory.createMatteBorder(15, 0, 0, 0, new java.awt.Color(255, 0, 51)));
        jPanel15.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        issuedbookscard.setFont(new java.awt.Font("Gurmukhi MN", 0, 36)); // NOI18N
        issuedbookscard.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_Sell_50px.png"))); // NOI18N
        issuedbookscard.setText("10");
        jPanel15.add(issuedbookscard, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, 140, 50));

        jPanel11.add(jPanel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 50, 190, 100));

        jPanel16.setBackground(new java.awt.Color(204, 204, 204));
        jPanel16.setBorder(javax.swing.BorderFactory.createMatteBorder(15, 0, 0, 0, new java.awt.Color(102, 102, 255)));
        jPanel16.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        defaulterlistcard.setFont(new java.awt.Font("Gurmukhi MN", 0, 36)); // NOI18N
        defaulterlistcard.setIcon(new javax.swing.ImageIcon(getClass().getResource("/adminIcons/icons8_List_of_Thumbnails_50px.png"))); // NOI18N
        defaulterlistcard.setText("10");
        jPanel16.add(defaulterlistcard, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, 140, -1));

        jPanel11.add(jPanel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 50, 190, 100));

        jLabel13.setFont(new java.awt.Font("Gujarati Sangam MN", 1, 12)); // NOI18N
        jLabel13.setText("Defaulter List");
        jPanel11.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 20, 100, -1));

        tbl_hstudentdetails.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Student ID", "Name", "Course", " Branch"
            }
        ));
        tbl_hstudentdetails.setColorBackgoundHead(new java.awt.Color(153, 153, 255));
        tbl_hstudentdetails.setColorFilasBackgound2(new java.awt.Color(255, 255, 255));
        tbl_hstudentdetails.setColorFilasForeground1(new java.awt.Color(0, 0, 0));
        tbl_hstudentdetails.setColorFilasForeground2(new java.awt.Color(0, 0, 0));
        tbl_hstudentdetails.setFuenteFilas(new java.awt.Font("Telugu MN", 1, 15)); // NOI18N
        tbl_hstudentdetails.setFuenteHead(new java.awt.Font("Tamil MN", 1, 20)); // NOI18N
        tbl_hstudentdetails.setRowHeight(40);
        jScrollPane1.setViewportView(tbl_hstudentdetails);

        jPanel11.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 210, 570, 210));

        jLabel15.setFont(new java.awt.Font("Gujarati Sangam MN", 1, 12)); // NOI18N
        jPanel11.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 200, 100, -1));

        jLabel16.setFont(new java.awt.Font("Gujarati Sangam MN", 1, 12)); // NOI18N
        jLabel16.setText("No of Books");
        jPanel11.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 20, 100, -1));

        jLabel14.setFont(new java.awt.Font("Gujarati Sangam MN", 1, 12)); // NOI18N
        jLabel14.setText("Student Details");
        jPanel11.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 180, 100, -1));

        jLabel17.setFont(new java.awt.Font("Gujarati Sangam MN", 1, 12)); // NOI18N
        jLabel17.setText("Book Details");
        jPanel11.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 460, 100, -1));

        tbl_hbookdetails.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Book ID", "Name", "Author ", " Quantity"
            }
        ));
        tbl_hbookdetails.setColorBackgoundHead(new java.awt.Color(153, 153, 255));
        tbl_hbookdetails.setColorFilasBackgound2(new java.awt.Color(255, 255, 255));
        tbl_hbookdetails.setColorFilasForeground1(new java.awt.Color(0, 0, 0));
        tbl_hbookdetails.setColorFilasForeground2(new java.awt.Color(0, 0, 0));
        tbl_hbookdetails.setFuenteFilas(new java.awt.Font("Telugu MN", 1, 15)); // NOI18N
        tbl_hbookdetails.setFuenteHead(new java.awt.Font("Tamil MN", 1, 20)); // NOI18N
        tbl_hbookdetails.setRowHeight(40);
        jScrollPane2.setViewportView(tbl_hbookdetails);

        jPanel11.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 490, 570, 210));

        panelPieChart.setLayout(new java.awt.BorderLayout());
        jPanel11.add(panelPieChart, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 260, 340, 350));

        getContentPane().add(jPanel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 70, 1070, 730));

        setSize(new java.awt.Dimension(1350, 800));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseClicked
        System.exit(0);        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel3MouseClicked

    private void jLabel89MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel89MouseClicked
        // TODO add your handling code here:
        ManageBooks MB = new ManageBooks();
        MB.setVisible(true);
        dispose();
    }//GEN-LAST:event_jLabel89MouseClicked

    private void jLabel89MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel89MouseEntered
        
            jPanel90.setBackground(mouseEnterColor);        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel89MouseEntered

    private void jLabel89MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel89MouseExited
             jPanel90.setBackground(mouseExitColor);        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel89MouseExited

    private void jLabel105MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel105MouseExited
             jPanel106.setBackground(mouseExitColor);        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel105MouseExited

    private void jLabel105MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel105MouseEntered
                jPanel106.setBackground(mouseEnterColor);        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel105MouseEntered

    private void jLabel121MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel121MouseClicked
        // TODO add your handling code here:
        IssueBook IS = new IssueBook();
        IS.setVisible(true);
        dispose();
    }//GEN-LAST:event_jLabel121MouseClicked

    private void jLabel121MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel121MouseEntered
            jPanel122.setBackground(mouseEnterColor);        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel121MouseEntered

    private void jLabel121MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel121MouseExited
        // TODO add your handling code here:
         jPanel122.setBackground(mouseExitColor); 
    }//GEN-LAST:event_jLabel121MouseExited

    private void jLabel137MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel137MouseClicked
        // TODO add your handling code here:
        ReturnBook rb = new ReturnBook();
        rb.setVisible(true);
        dispose();
    }//GEN-LAST:event_jLabel137MouseClicked

    private void jLabel169MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel169MouseClicked
        // TODO add your handling code here:
        ViewAllRecords vir = new ViewAllRecords();
        vir.setVisible(true);
        dispose();
    }//GEN-LAST:event_jLabel169MouseClicked

    private void jLabel137MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel137MouseEntered
        // TODO add your handling code here:
        jPanel138.setBackground(mouseEnterColor);
    }//GEN-LAST:event_jLabel137MouseEntered

    private void jLabel137MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel137MouseExited
        // TODO add your handling code here:
        jPanel138.setBackground(mouseExitColor);
    }//GEN-LAST:event_jLabel137MouseExited

    private void jLabel169MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel169MouseEntered
        // TODO add your handling code here:
        jPanel170.setBackground(mouseEnterColor);
    }//GEN-LAST:event_jLabel169MouseEntered

    private void jLabel169MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel169MouseExited
        // TODO add your handling code here:
        jPanel170.setBackground(mouseEnterColor);
    }//GEN-LAST:event_jLabel169MouseExited

    private void jLabel105MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel105MouseClicked
        // TODO add your handling code here:
        ManageStudents ms = new ManageStudents();
        ms.setVisible(true);
        dispose();
    }//GEN-LAST:event_jLabel105MouseClicked

    private void jLabel201MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel201MouseClicked
        // TODO add your handling code here:
        IssueBookDetails ibd = new IssueBookDetails();
        ibd.setVisible(true);
        dispose();
        
    }//GEN-LAST:event_jLabel201MouseClicked

    private void jLabel201MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel201MouseExited
        // TODO add your handling code here:
        jPanel202.setBackground(mouseExitColor);
    }//GEN-LAST:event_jLabel201MouseExited

    private void jLabel201MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel201MouseEntered
        // TODO add your handling code here:
         jPanel202.setBackground(mouseEnterColor);
    }//GEN-LAST:event_jLabel201MouseEntered

    private void jLabel153MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel153MouseClicked
        // TODO add your handling code here:
        DefaulterList dl = new DefaulterList();
        dl.setVisible(true);
        dispose();
    }//GEN-LAST:event_jLabel153MouseClicked

    private void jLabel153MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel153MouseExited
        // TODO add your handling code here:
        jPanel154.setBackground(mouseExitColor);
    }//GEN-LAST:event_jLabel153MouseExited

    private void jLabel153MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel153MouseEntered
        // TODO add your handling code here:
         jPanel154.setBackground(mouseEnterColor);
    }//GEN-LAST:event_jLabel153MouseEntered

    private void jLabel57MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel57MouseClicked
        // TODO add your handling code here:
        
        LoginPage lp =new LoginPage();
        lp.setVisible(true);
        dispose();
    }//GEN-LAST:event_jLabel57MouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new HomePage().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel bookscard;
    private javax.swing.JLabel defaulterlistcard;
    private javax.swing.JLabel issuedbookscard;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel100;
    private javax.swing.JLabel jLabel101;
    private javax.swing.JLabel jLabel102;
    private javax.swing.JLabel jLabel103;
    private javax.swing.JLabel jLabel104;
    private javax.swing.JLabel jLabel105;
    private javax.swing.JLabel jLabel106;
    private javax.swing.JLabel jLabel107;
    private javax.swing.JLabel jLabel108;
    private javax.swing.JLabel jLabel109;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel110;
    private javax.swing.JLabel jLabel111;
    private javax.swing.JLabel jLabel112;
    private javax.swing.JLabel jLabel113;
    private javax.swing.JLabel jLabel114;
    private javax.swing.JLabel jLabel115;
    private javax.swing.JLabel jLabel116;
    private javax.swing.JLabel jLabel117;
    private javax.swing.JLabel jLabel118;
    private javax.swing.JLabel jLabel119;
    private javax.swing.JLabel jLabel120;
    private javax.swing.JLabel jLabel121;
    private javax.swing.JLabel jLabel122;
    private javax.swing.JLabel jLabel123;
    private javax.swing.JLabel jLabel124;
    private javax.swing.JLabel jLabel125;
    private javax.swing.JLabel jLabel126;
    private javax.swing.JLabel jLabel127;
    private javax.swing.JLabel jLabel128;
    private javax.swing.JLabel jLabel129;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel130;
    private javax.swing.JLabel jLabel131;
    private javax.swing.JLabel jLabel132;
    private javax.swing.JLabel jLabel133;
    private javax.swing.JLabel jLabel134;
    private javax.swing.JLabel jLabel135;
    private javax.swing.JLabel jLabel136;
    private javax.swing.JLabel jLabel137;
    private javax.swing.JLabel jLabel138;
    private javax.swing.JLabel jLabel139;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel140;
    private javax.swing.JLabel jLabel141;
    private javax.swing.JLabel jLabel142;
    private javax.swing.JLabel jLabel143;
    private javax.swing.JLabel jLabel144;
    private javax.swing.JLabel jLabel145;
    private javax.swing.JLabel jLabel146;
    private javax.swing.JLabel jLabel147;
    private javax.swing.JLabel jLabel148;
    private javax.swing.JLabel jLabel149;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel150;
    private javax.swing.JLabel jLabel151;
    private javax.swing.JLabel jLabel152;
    private javax.swing.JLabel jLabel153;
    private javax.swing.JLabel jLabel154;
    private javax.swing.JLabel jLabel155;
    private javax.swing.JLabel jLabel156;
    private javax.swing.JLabel jLabel157;
    private javax.swing.JLabel jLabel158;
    private javax.swing.JLabel jLabel159;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel160;
    private javax.swing.JLabel jLabel161;
    private javax.swing.JLabel jLabel162;
    private javax.swing.JLabel jLabel163;
    private javax.swing.JLabel jLabel164;
    private javax.swing.JLabel jLabel165;
    private javax.swing.JLabel jLabel166;
    private javax.swing.JLabel jLabel167;
    private javax.swing.JLabel jLabel168;
    private javax.swing.JLabel jLabel169;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel170;
    private javax.swing.JLabel jLabel171;
    private javax.swing.JLabel jLabel172;
    private javax.swing.JLabel jLabel173;
    private javax.swing.JLabel jLabel174;
    private javax.swing.JLabel jLabel175;
    private javax.swing.JLabel jLabel176;
    private javax.swing.JLabel jLabel177;
    private javax.swing.JLabel jLabel178;
    private javax.swing.JLabel jLabel179;
    private javax.swing.JLabel jLabel180;
    private javax.swing.JLabel jLabel181;
    private javax.swing.JLabel jLabel182;
    private javax.swing.JLabel jLabel183;
    private javax.swing.JLabel jLabel184;
    private javax.swing.JLabel jLabel185;
    private javax.swing.JLabel jLabel186;
    private javax.swing.JLabel jLabel187;
    private javax.swing.JLabel jLabel188;
    private javax.swing.JLabel jLabel189;
    private javax.swing.JLabel jLabel190;
    private javax.swing.JLabel jLabel191;
    private javax.swing.JLabel jLabel192;
    private javax.swing.JLabel jLabel193;
    private javax.swing.JLabel jLabel194;
    private javax.swing.JLabel jLabel195;
    private javax.swing.JLabel jLabel196;
    private javax.swing.JLabel jLabel197;
    private javax.swing.JLabel jLabel198;
    private javax.swing.JLabel jLabel199;
    private javax.swing.JLabel jLabel200;
    private javax.swing.JLabel jLabel201;
    private javax.swing.JLabel jLabel202;
    private javax.swing.JLabel jLabel203;
    private javax.swing.JLabel jLabel204;
    private javax.swing.JLabel jLabel205;
    private javax.swing.JLabel jLabel206;
    private javax.swing.JLabel jLabel207;
    private javax.swing.JLabel jLabel208;
    private javax.swing.JLabel jLabel209;
    private javax.swing.JLabel jLabel210;
    private javax.swing.JLabel jLabel211;
    private javax.swing.JLabel jLabel212;
    private javax.swing.JLabel jLabel213;
    private javax.swing.JLabel jLabel214;
    private javax.swing.JLabel jLabel215;
    private javax.swing.JLabel jLabel216;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel52;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel56;
    private javax.swing.JLabel jLabel57;
    private javax.swing.JLabel jLabel58;
    private javax.swing.JLabel jLabel59;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel60;
    private javax.swing.JLabel jLabel61;
    private javax.swing.JLabel jLabel62;
    private javax.swing.JLabel jLabel63;
    private javax.swing.JLabel jLabel64;
    private javax.swing.JLabel jLabel65;
    private javax.swing.JLabel jLabel66;
    private javax.swing.JLabel jLabel67;
    private javax.swing.JLabel jLabel68;
    private javax.swing.JLabel jLabel69;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel70;
    private javax.swing.JLabel jLabel71;
    private javax.swing.JLabel jLabel72;
    private javax.swing.JLabel jLabel73;
    private javax.swing.JLabel jLabel74;
    private javax.swing.JLabel jLabel75;
    private javax.swing.JLabel jLabel76;
    private javax.swing.JLabel jLabel77;
    private javax.swing.JLabel jLabel78;
    private javax.swing.JLabel jLabel79;
    private javax.swing.JLabel jLabel80;
    private javax.swing.JLabel jLabel81;
    private javax.swing.JLabel jLabel82;
    private javax.swing.JLabel jLabel83;
    private javax.swing.JLabel jLabel84;
    private javax.swing.JLabel jLabel85;
    private javax.swing.JLabel jLabel86;
    private javax.swing.JLabel jLabel87;
    private javax.swing.JLabel jLabel88;
    private javax.swing.JLabel jLabel89;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jLabel90;
    private javax.swing.JLabel jLabel91;
    private javax.swing.JLabel jLabel92;
    private javax.swing.JLabel jLabel93;
    private javax.swing.JLabel jLabel94;
    private javax.swing.JLabel jLabel95;
    private javax.swing.JLabel jLabel96;
    private javax.swing.JLabel jLabel97;
    private javax.swing.JLabel jLabel98;
    private javax.swing.JLabel jLabel99;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel100;
    private javax.swing.JPanel jPanel101;
    private javax.swing.JPanel jPanel102;
    private javax.swing.JPanel jPanel103;
    private javax.swing.JPanel jPanel104;
    private javax.swing.JPanel jPanel105;
    private javax.swing.JPanel jPanel106;
    private javax.swing.JPanel jPanel107;
    private javax.swing.JPanel jPanel108;
    private javax.swing.JPanel jPanel109;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel110;
    private javax.swing.JPanel jPanel111;
    private javax.swing.JPanel jPanel112;
    private javax.swing.JPanel jPanel113;
    private javax.swing.JPanel jPanel114;
    private javax.swing.JPanel jPanel115;
    private javax.swing.JPanel jPanel116;
    private javax.swing.JPanel jPanel117;
    private javax.swing.JPanel jPanel118;
    private javax.swing.JPanel jPanel119;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel120;
    private javax.swing.JPanel jPanel121;
    private javax.swing.JPanel jPanel122;
    private javax.swing.JPanel jPanel123;
    private javax.swing.JPanel jPanel124;
    private javax.swing.JPanel jPanel125;
    private javax.swing.JPanel jPanel126;
    private javax.swing.JPanel jPanel127;
    private javax.swing.JPanel jPanel128;
    private javax.swing.JPanel jPanel129;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel130;
    private javax.swing.JPanel jPanel131;
    private javax.swing.JPanel jPanel132;
    private javax.swing.JPanel jPanel133;
    private javax.swing.JPanel jPanel134;
    private javax.swing.JPanel jPanel135;
    private javax.swing.JPanel jPanel136;
    private javax.swing.JPanel jPanel137;
    private javax.swing.JPanel jPanel138;
    private javax.swing.JPanel jPanel139;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel140;
    private javax.swing.JPanel jPanel141;
    private javax.swing.JPanel jPanel142;
    private javax.swing.JPanel jPanel143;
    private javax.swing.JPanel jPanel144;
    private javax.swing.JPanel jPanel145;
    private javax.swing.JPanel jPanel146;
    private javax.swing.JPanel jPanel147;
    private javax.swing.JPanel jPanel148;
    private javax.swing.JPanel jPanel149;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel150;
    private javax.swing.JPanel jPanel151;
    private javax.swing.JPanel jPanel152;
    private javax.swing.JPanel jPanel153;
    private javax.swing.JPanel jPanel154;
    private javax.swing.JPanel jPanel155;
    private javax.swing.JPanel jPanel156;
    private javax.swing.JPanel jPanel157;
    private javax.swing.JPanel jPanel158;
    private javax.swing.JPanel jPanel159;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel160;
    private javax.swing.JPanel jPanel161;
    private javax.swing.JPanel jPanel162;
    private javax.swing.JPanel jPanel163;
    private javax.swing.JPanel jPanel164;
    private javax.swing.JPanel jPanel165;
    private javax.swing.JPanel jPanel166;
    private javax.swing.JPanel jPanel167;
    private javax.swing.JPanel jPanel168;
    private javax.swing.JPanel jPanel169;
    private javax.swing.JPanel jPanel170;
    private javax.swing.JPanel jPanel171;
    private javax.swing.JPanel jPanel172;
    private javax.swing.JPanel jPanel173;
    private javax.swing.JPanel jPanel174;
    private javax.swing.JPanel jPanel175;
    private javax.swing.JPanel jPanel176;
    private javax.swing.JPanel jPanel177;
    private javax.swing.JPanel jPanel178;
    private javax.swing.JPanel jPanel179;
    private javax.swing.JPanel jPanel180;
    private javax.swing.JPanel jPanel181;
    private javax.swing.JPanel jPanel182;
    private javax.swing.JPanel jPanel183;
    private javax.swing.JPanel jPanel184;
    private javax.swing.JPanel jPanel185;
    private javax.swing.JPanel jPanel186;
    private javax.swing.JPanel jPanel187;
    private javax.swing.JPanel jPanel188;
    private javax.swing.JPanel jPanel189;
    private javax.swing.JPanel jPanel190;
    private javax.swing.JPanel jPanel191;
    private javax.swing.JPanel jPanel192;
    private javax.swing.JPanel jPanel193;
    private javax.swing.JPanel jPanel194;
    private javax.swing.JPanel jPanel195;
    private javax.swing.JPanel jPanel196;
    private javax.swing.JPanel jPanel197;
    private javax.swing.JPanel jPanel198;
    private javax.swing.JPanel jPanel199;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel200;
    private javax.swing.JPanel jPanel201;
    private javax.swing.JPanel jPanel202;
    private javax.swing.JPanel jPanel203;
    private javax.swing.JPanel jPanel204;
    private javax.swing.JPanel jPanel205;
    private javax.swing.JPanel jPanel206;
    private javax.swing.JPanel jPanel207;
    private javax.swing.JPanel jPanel208;
    private javax.swing.JPanel jPanel209;
    private javax.swing.JPanel jPanel210;
    private javax.swing.JPanel jPanel211;
    private javax.swing.JPanel jPanel212;
    private javax.swing.JPanel jPanel213;
    private javax.swing.JPanel jPanel214;
    private javax.swing.JPanel jPanel215;
    private javax.swing.JPanel jPanel216;
    private javax.swing.JPanel jPanel217;
    private javax.swing.JPanel jPanel26;
    private javax.swing.JPanel jPanel27;
    private javax.swing.JPanel jPanel28;
    private javax.swing.JPanel jPanel29;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel30;
    private javax.swing.JPanel jPanel31;
    private javax.swing.JPanel jPanel32;
    private javax.swing.JPanel jPanel33;
    private javax.swing.JPanel jPanel34;
    private javax.swing.JPanel jPanel35;
    private javax.swing.JPanel jPanel36;
    private javax.swing.JPanel jPanel37;
    private javax.swing.JPanel jPanel38;
    private javax.swing.JPanel jPanel39;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel40;
    private javax.swing.JPanel jPanel41;
    private javax.swing.JPanel jPanel42;
    private javax.swing.JPanel jPanel43;
    private javax.swing.JPanel jPanel44;
    private javax.swing.JPanel jPanel45;
    private javax.swing.JPanel jPanel46;
    private javax.swing.JPanel jPanel47;
    private javax.swing.JPanel jPanel48;
    private javax.swing.JPanel jPanel49;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel50;
    private javax.swing.JPanel jPanel51;
    private javax.swing.JPanel jPanel52;
    private javax.swing.JPanel jPanel53;
    private javax.swing.JPanel jPanel54;
    private javax.swing.JPanel jPanel55;
    private javax.swing.JPanel jPanel56;
    private javax.swing.JPanel jPanel57;
    private javax.swing.JPanel jPanel58;
    private javax.swing.JPanel jPanel59;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel60;
    private javax.swing.JPanel jPanel61;
    private javax.swing.JPanel jPanel62;
    private javax.swing.JPanel jPanel63;
    private javax.swing.JPanel jPanel64;
    private javax.swing.JPanel jPanel65;
    private javax.swing.JPanel jPanel66;
    private javax.swing.JPanel jPanel67;
    private javax.swing.JPanel jPanel68;
    private javax.swing.JPanel jPanel69;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel70;
    private javax.swing.JPanel jPanel71;
    private javax.swing.JPanel jPanel72;
    private javax.swing.JPanel jPanel73;
    private javax.swing.JPanel jPanel74;
    private javax.swing.JPanel jPanel75;
    private javax.swing.JPanel jPanel76;
    private javax.swing.JPanel jPanel77;
    private javax.swing.JPanel jPanel78;
    private javax.swing.JPanel jPanel79;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel80;
    private javax.swing.JPanel jPanel81;
    private javax.swing.JPanel jPanel82;
    private javax.swing.JPanel jPanel83;
    private javax.swing.JPanel jPanel84;
    private javax.swing.JPanel jPanel85;
    private javax.swing.JPanel jPanel86;
    private javax.swing.JPanel jPanel87;
    private javax.swing.JPanel jPanel88;
    private javax.swing.JPanel jPanel89;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JPanel jPanel90;
    private javax.swing.JPanel jPanel91;
    private javax.swing.JPanel jPanel92;
    private javax.swing.JPanel jPanel93;
    private javax.swing.JPanel jPanel94;
    private javax.swing.JPanel jPanel95;
    private javax.swing.JPanel jPanel96;
    private javax.swing.JPanel jPanel97;
    private javax.swing.JPanel jPanel98;
    private javax.swing.JPanel jPanel99;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JPanel panelPieChart;
    private javax.swing.JLabel studentscard;
    private rojerusan.RSTableMetro tbl_hbookdetails;
    private rojerusan.RSTableMetro tbl_hstudentdetails;
    // End of variables declaration//GEN-END:variables
}
