import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.time.LocalDate;

public class DojoSystem extends JFrame{
    private DojoManager manager;
    private JTable studentTable,senseiTable,lessonTable;
    private DefaultTableModel sm,se,le;

    public DojoSystem(){
        super("🥋 Dojo Management System");
        manager=new DojoManager();

        UIManager.put("Table.gridColor",new Color(220,220,220));
        UIManager.put("Table.showVerticalLines",false);
        UIManager.put("Table.showHorizontalLines",false);
        UIManager.put("TabbedPane.selected",new Color(240,240,240));
        UIManager.put("TabbedPane.contentOpaque",false);
        UIManager.put("TabbedPane.tabInsets",new Insets(10,20,10,20));

        setLayout(new BorderLayout());
        JTabbedPane tabs=new JTabbedPane(JTabbedPane.TOP,JTabbedPane.SCROLL_TAB_LAYOUT);
        tabs.setFont(new Font("SansSerif",Font.BOLD,15));

        sm=new DefaultTableModel(new String[]{"ID","Name","Belt"},0);
        studentTable=new JTable(sm);
        JPanel sp=buildPanel(studentTable,"Student",new Color(245,250,255));
        tabs.addTab("Students",sp);

        se=new DefaultTableModel(new String[]{"ID","Name","Specialty"},0);
        senseiTable=new JTable(se);
        JPanel sep=buildPanel(senseiTable,"Sensei",new Color(250,245,255));
        tabs.addTab("Senseis",sep);

        le=new DefaultTableModel(new String[]{"ID","Student","Sensei","Date"},0);
        lessonTable=new JTable(le);
        JPanel lp=buildPanel(lessonTable,"Lesson",new Color(245,255,245,250));
        tabs.addTab("Lessons",lp);

        add(tabs,BorderLayout.CENTER);
        refreshTables();

        setSize(900,600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private JPanel buildPanel(JTable table,String type,Color bgColor){
        JPanel p=new JPanel(new BorderLayout()){
            @Override
            protected void paintComponent(Graphics g){
                super.paintComponent(g);
                Graphics2D g2=(Graphics2D)g;
                g2.setPaint(new GradientPaint(0,0,bgColor,0,getHeight(),Color.WHITE));
                g2.fillRect(0,0,getWidth(),getHeight());
            }
        };
        p.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));

        table.setFont(new Font("SansSerif",Font.PLAIN,14));
        table.setRowHeight(30);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0,0));
        table.setFillsViewportHeight(true);

        table.setDefaultRenderer(Object.class,new DefaultTableCellRenderer(){
            @Override
            public Component getTableCellRendererComponent(JTable t,Object val,boolean sel,boolean focus,int row,int col){
                Component c=super.getTableCellRendererComponent(t,val,sel,focus,row,col);
                if(!sel){
                    c.setBackground(row%2==0?new Color(250,250,250):new Color(235,240,245));
                }
                return c;
            }
        });

        JTableHeader header=table.getTableHeader();
        header.setFont(new Font("SansSerif",Font.BOLD,15));
        header.setBackground(new Color(60,63,65));
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(),35));

        JScrollPane scroll=new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        p.add(scroll,BorderLayout.CENTER);

        JPanel btns=new JPanel(new FlowLayout(FlowLayout.CENTER,15,12));
        btns.setOpaque(false);
        JButton add=styleButton("Add "+type,new Color(46,204,113));
        JButton edit=styleButton("Edit",new Color(52,152,219));
        JButton del=styleButton("Delete",new Color(231,76,60));

        btns.add(add);
        btns.add(edit);
        btns.add(del);
        p.add(btns,BorderLayout.SOUTH);

        attachActions(type,table,add,edit,del);
        return p;
    }

    private JButton styleButton(String text,Color bg){
        JButton b=new JButton(text){
            @Override
            protected void paintComponent(Graphics g){
                Graphics2D g2=(Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0,0,getWidth(),getHeight(),20,20);
                super.paintComponent(g2);
                g2.dispose();
            }
        };

        b.setFont(new Font("SansSerif",Font.BOLD,14));
        b.setBackground(bg);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setContentAreaFilled(false);
        b.setOpaque(false);
        b.setBorder(BorderFactory.createEmptyBorder(10,20,10,20));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));

        b.addMouseListener(new java.awt.event.MouseAdapter(){
            public void mouseEntered(java.awt.event.MouseEvent e){
                b.setBackground(bg.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent e){
                b.setBackground(bg);
            }
        });
        return b;
    }

    private void attachActions(String type,JTable table,JButton add,JButton edit,JButton del){
        if(type.equals("Student")){
            add.addActionListener(e->{
                String name=JOptionPane.showInputDialog("Name:");
                String belt=JOptionPane.showInputDialog("Belt:");
                if (name!=null && belt!=null){
                    int id=manager.students.size()+1;
                    manager.addStudent(new Student(id,name,belt));
                    refreshTables();
                }
            });
            edit.addActionListener(e->{
                int row=table.getSelectedRow();
                if(row>=0){
                    Student s=manager.students.get(row);
                    String name=JOptionPane.showInputDialog("Edit Name:",s.getName());
                    String belt=JOptionPane.showInputDialog("Edit Belt:",s.getBelt());
                    if (name != null && belt != null){
                        manager.updateStudent(row,new Student(s.getId(),name,belt));
                        refreshTables();
                    }
                }
            });
            del.addActionListener(e->{
                int row=table.getSelectedRow();
                if(row >= 0){
                    manager.deleteStudent(row);
                    refreshTables();
                }
            });
        }

        if(type.equals("Sensei")){
            add.addActionListener(e->{
                String name=JOptionPane.showInputDialog("Name:");
                String sp=JOptionPane.showInputDialog("Specialty:");
                if (name!=null && sp!=null){
                    int id=manager.senseis.size()+1;
                    manager.addSensei(new Sensei(id,name,sp));
                    refreshTables();
                }
            });
            edit.addActionListener(e->{
                int row=table.getSelectedRow();
                if (row >= 0){
                    Sensei s=manager.senseis.get(row);
                    String name=JOptionPane.showInputDialog("Edit Name:", s.getName());
                    String sp=JOptionPane.showInputDialog("Edit Specialty:",s.getSpecialty());
                    if (name!=null && sp!=null) {
                        manager.updateSensei(row,new Sensei(s.getId(),name,sp));
                        refreshTables();
                    }
                }
            });
            del.addActionListener(e -> {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    manager.deleteSensei(row);
                    refreshTables();
                }
            });
        }

        if(type.equals("Lesson")){
            add.addActionListener(e->{
                if(manager.students.isEmpty() || manager.senseis.isEmpty()) {
                    JOptionPane.showMessageDialog(this,"Add Student and Sensei first!");
                    return;
                }
                Student s = (Student) JOptionPane.showInputDialog(this, "Choose Student:", "Lesson",
                        JOptionPane.QUESTION_MESSAGE, null, manager.students.toArray(), manager.students.get(0));
                Sensei se = (Sensei) JOptionPane.showInputDialog(this, "Choose Sensei:", "Lesson",
                        JOptionPane.QUESTION_MESSAGE,null, manager.senseis.toArray(), manager.senseis.get(0));
                String d = JOptionPane.showInputDialog("Date (yyyy-mm-dd):");
                if(s != null && se != null && d != null){
                    int id = manager.lessons.size() + 1;
                    manager.addLesson(new Lesson(id, s, se, LocalDate.parse(d)));
                    refreshTables();
                }
            });
            del.addActionListener(e -> {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    manager.deleteLesson(row);
                    refreshTables();
                }
            });
        }
    }

    private void refreshTables(){
        sm.setRowCount(0);
        for(Student s:manager.students)
            sm.addRow(new Object[]{s.getId(),s.getName(),s.getBelt()});

        se.setRowCount(0);
        for(Sensei s:manager.senseis)
            se.addRow(new Object[]{s.getId(),s.getName(),s.getSpecialty()});

        le.setRowCount(0);
        for(Lesson l:manager.lessons)
            le.addRow(new Object[]{l.getId(),l.getStudent().getName(),l.getSensei().getName(),l.getDate()});
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(()->new DojoSystem().setVisible(true));
    }
}