package ui;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;

//游戏主界面
public class GameJFrame extends JFrame implements KeyListener , ActionListener {

    int[][] data=new int[4][4];
    int x=0;
    int y=0;
    int step=0;
    String path ="image/animal/animal3/";
    int [][]win={
        {1,2,3,4},
        {5,6,7,8},
        {9,10,11,12},
        {13,14,15,0},
    };
    JMenuItem replayItem = new JMenuItem("重新开始游戏");
    JMenuItem reLoginItem = new JMenuItem("重新登录");
    JMenuItem closeItem = new JMenuItem("关闭游戏");

    JMenuItem accountItem = new JMenuItem("公众号");
    JMenuItem girl = new JMenuItem("美女");
    JMenuItem animal = new JMenuItem("动物");
    JMenuItem sport = new JMenuItem("运动");

    public  GameJFrame() {
       initJFrame();
       
       initJMenuBar();

       initData();

       initImage();
       this.setVisible(true);
   }

    private void initData() {
       //打乱图片
        int[] tempArr={0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};
        Random random=new Random();
        int temp;
        for(int i=0;i<tempArr.length;i++){
            int index=random.nextInt(tempArr.length);
            temp=tempArr[i];
            tempArr[i]=tempArr[index];
            tempArr[index]=temp;
        }

        temp=0;
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++){
                if(tempArr[temp]==0){
                    x=i;
                    y=j;
                }
                    data[i][j]=tempArr[temp];


                temp++;
            }
        }
    }

    private void initImage() {
       //加载图片
        this.getContentPane().removeAll();
        if(victory()){
            JLabel winJLabel=new JLabel(new ImageIcon("image/win.png"));
            winJLabel.setBounds(203,283,197,73);
            this.getContentPane().add(winJLabel);
        }
        JLabel stepCount=new JLabel("步数："+step);
        stepCount.setBounds(50,30,100,20);
        this.getContentPane().add(stepCount);
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j< 4; j++) {
                int number=data[i][j];
                JLabel label = new JLabel(new ImageIcon(path+number+".jpg"));
                label.setBounds(105*j+83, 105*i+134, 105, 105);
                label.setBorder(new BevelBorder(BevelBorder.LOWERED));
                this.getContentPane().add(label);

            }
        }
        //添加背景
        JLabel background = new JLabel(new ImageIcon("image/background.png"));
        background.setBounds(40, 40, 508, 560);
        this.getContentPane().add(background);
        this.getContentPane().repaint();
    }

    private void initJMenuBar() {
        //功能菜单
        JMenuBar menuBar = new JMenuBar();

        JMenu functionMenu = new JMenu("功能");
        JMenu aboutMenu = new JMenu("关于");
        JMenu changeImage = new JMenu("更换图片");

        changeImage.add(girl);
        changeImage.add(animal);
        changeImage.add(sport);

        functionMenu.add(changeImage);
        functionMenu.add(replayItem);
        functionMenu.add(reLoginItem);
        functionMenu.add(closeItem);

        aboutMenu.add(accountItem);

        replayItem.addActionListener(this);
        reLoginItem.addActionListener(this);
        closeItem.addActionListener(this);
        accountItem.addActionListener(this);
        girl.addActionListener(this);
        animal.addActionListener(this);
        sport.addActionListener(this);


        menuBar.add(functionMenu);
        menuBar.add(aboutMenu);

        this.setJMenuBar(menuBar);
    }

    private void initJFrame() {
        //界面设置参数
        this.setSize(603,680);
        this.setTitle("拼图游戏");
        this.setAlwaysOnTop(true);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setLayout(null);
        this.addKeyListener(this);
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if(code==65){
            this.getContentPane().removeAll();
            JLabel all=new JLabel(new ImageIcon(path+"all.jpg"));
            all.setBounds(83,134,420,420);
            this.getContentPane().add(all);
            JLabel background=new JLabel(new ImageIcon("image/background.png"));
            background.setBounds(40,40,508,560);
            this.getContentPane().add(background);
            this.getContentPane().repaint();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
       if(victory()){
           return;
       }
        int code = e.getKeyCode();
       if(code == 37){
           System.out.println("左");
           if(y==3)return;
           data[x][y]=data[x][y+1];
           data[x][y+1]=0;
           y++;
           step++;
           initImage();
       }else if(code == 38){
           System.out.println("上");
           if(x==3)return;
           data[x][y]=data[x+1][y];
           data[x+1][y]=0;
           x++;
           step++;
           initImage();
       }else if(code == 39){
           System.out.println("右");
           if(y==0)return;
           data[x][y]=data[x][y-1];
           data[x][y-1]=0;
           y--;
           step++;
           initImage();
       }else if(code == 40){
           System.out.println("下");
           if(x==0)return;
           data[x][y]=data[x-1][y];
           data[x-1][y]=0;
           x--;
           step++;
           initImage();
       }else if(code == 65){
           initImage();
       }else if(code == 87){
           data=new int[][] {
                   {1,2,3,4},
                   {5,6,7,8},
                   {9,10,11,12},
                   {13,14,15,0},
           };
            initImage();
       }
    }
    public  boolean victory(){

        for(int i=0;i< data.length;i++){
            for(int j=0;j< data[i].length;j++){
                if(data[i][j]!=win[i][j]){
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object obj=e.getSource();
        Random r=new Random();
        if(obj==replayItem){
            step=0;
            initData();
            initImage();

        }else if(obj==reLoginItem){
            this.setVisible(false);
            new LoginJFrame();
        }else if(obj==closeItem){
            System.exit(0);
        }else if(obj==accountItem){
            JDialog dialog=new JDialog();
            JLabel label=new JLabel(new ImageIcon("image/about.png"));
            label.setBounds(0,0,258,258);
            dialog.getContentPane().add(label);
            dialog.setSize(344,344);
            dialog.setAlwaysOnTop(true);
            dialog.setLocationRelativeTo(null);
            dialog.setModal(true);
            dialog.setVisible(true);
        }else if(obj==girl){
            int numg=r.nextInt(1,14);
            path="image/girl/girl"+numg+"/";
            step=0;
            initData();
            initImage();
        }else if(obj==animal){
            int numg=r.nextInt(1,9);
            path="image/animal/animal"+numg+"/";
            step=0;
            initData();
            initImage();
        }else if(obj==sport){
            int numg=r.nextInt(1,11);
            path="image/sport/sport"+numg+"/";
            step=0;
            initData();
            initImage();
        }
    }
}
