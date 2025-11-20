package com.example.talkroom;

import static com.example.talkroom.Msg.*;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.chatcommon.MsgInfo;
import com.google.android.material.navigation.NavigationView;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class chatroom extends AppCompatActivity implements View.OnClickListener,Idchoose {
     EditText dt;

    MesAdapter mesAdapter;
    Socket socket;
    ObjectInput oi = null;
    ObjectOutput oo = null;
    DrawerLayout drawerLayout;
    String person = "0";
    int myid;     //我的头像id
    NavigationView navigationView;
    String myname;//我的名字
    RecyclerView recy;
    private BlockingQueue<String> mesqueue = new LinkedBlockingQueue<>();
    List<Msg> lists;
    //在这里更新UI,网络通信等耗时操作不能在主线程上进行，所以让子线程进行耗时任务，最后用handler将结果返回去更新UI,UI的更新必须在主线程
    //拿到主线程的消息队列控制器，返回一个looper对象，用于handle和主线程绑定
    //每次子线程发来的消息，都会在这里接收到，并且回调重写的方法；
    private Handler handler = new Handler(Looper.getMainLooper()){
        @Override
        public void handleMessage(@NonNull Message msg) {
           if(msg.what==1){
               MsgInfo mi = (MsgInfo) msg.obj;
               String messs =  mi.getMes();
                person =  mi.getName().split("×")[1];
                String newname = mi.getName().split("×")[0];
               lists.add(new Msg(messs,mi.getId(),newname,mi.getTime(),TYPE_RECEIVE));
               mesAdapter.notifyItemInserted(lists.size() - 1);
               recy.scrollToPosition(lists.size()-1);
               dt.setText("");
           }
           else if(msg.what==2){
               MsgInfo mi = (MsgInfo) msg.obj;
               String messs =  mi.getMes();
               lists.add(new Msg(messs,mi.getId(),mi.getName(),mi.getTime(),TYPE_SENT));
               mesAdapter.notifyItemInserted(lists.size() - 1);
               recy.scrollToPosition(lists.size()-1);
               dt.setText("");
           }
        }
    };
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //隐藏状态栏
        getWindow().setFlags(
                WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);//为了使得输入框上移
        setContentView(R.layout.activity_chatroom);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //选择头像的碎片
        Intent intent = getIntent();
        myname = intent.getStringExtra("namesss");


        FragmentManager manager = getSupportFragmentManager();
        FragmentTransaction begun = manager.beginTransaction();
        begun.replace(R.id.main,new IdFragment());
        begun.addToBackStack(null);
        begun.commit();


//        myid = R.drawable.idpicture;
         new  Thread(() -> {
             try {
                 socket = new Socket("172.20.10.3",6666);
                 Thread readserver = new Thread(new ReadFroServer(socket));
                 Thread writeserver = new Thread(new WriteToServer(socket));
                 readserver.start();
                 writeserver.start();
             } catch (IOException e) {
                 throw new RuntimeException(e);
             }
         }).start();
        //确定我的头像和名字
        @SuppressLint({"MissingInflatedId", "LocalSuppress"})
        Button button = (Button) findViewById(R.id.sents);
        dt = (EditText)findViewById(R.id.et);
        lists = new ArrayList<>();
//        lists.add(new Msg("swy", R.drawable.id1,"swy","2025-07-29 05:20:00",TYPE_RECEIVE));
        mesAdapter = new MesAdapter(lists);
         recy = (RecyclerView)findViewById(R.id.recy);
        LinearLayoutManager llm = new LinearLayoutManager(chatroom.this);
        llm.setOrientation(LinearLayoutManager.VERTICAL);
        recy.setLayoutManager(llm);
        recy.setAdapter(mesAdapter);
        button.setOnClickListener(this);
        Button bt = (Button) findViewById(R.id.backlogin);
        bt.setOnClickListener(this);
        navigationView = (NavigationView)findViewById(R.id.navidation);
        drawerLayout = (DrawerLayout)findViewById(R.id.swy);
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                if(menuItem.getItemId()==R.id.gainame){
                    drawerLayout.closeDrawer(Gravity.RIGHT);
                    FragmentManager manager = getSupportFragmentManager();
                    FragmentTransaction begun = manager.beginTransaction();
                    begun.replace(R.id.main,new fragmentnewname());
                    begun.commit();
                } else if (menuItem.getItemId()==R.id.gaititle) {
                    drawerLayout.closeDrawer(Gravity.RIGHT);
                    FragmentManager manager = getSupportFragmentManager();
                    FragmentTransaction begun = manager.beginTransaction();
                    begun.replace(R.id.main,new IdFragment());
                    begun.commit();

                }
                else if (menuItem.getItemId()==R.id.exitapp) {
                     finish();
                }
                return true;
            }
        });
    }

    @Override
    public void onClick(View view) {
         if(view.getId()==R.id.sents){
             String  mees = dt.getText().toString();
             if(!("".equals(mees)))
             {
                 mesqueue.add(mees);
//            lists.add(new Msg(mes, TYPE_SENT));
//            mesAdapter.notifyItemInserted(lists.size() - 1);
//            recy.scrollToPosition(lists.size()-1);
//            dt.setText("");
             }
         } else if (view.getId()==R.id.backlogin) {
//             try{
//                 if(oi != null){
//                     oi.close();
//                     oi = null;
//                 }
//                 if(oo!=null){
//                     oo.close();
//                     oo = null;
//                 }
//             } catch (IOException e){
//                 throw  new RuntimeException(e);
//             }
             finish();
         }

    }

    @Override
    public void idchoose(int s) {
        myid = s;
    }

    @Override
    public void name(String ss) {
        if(ss!=null){
            myname = ss;
        }
    }

    //得到消息
    class ReadFroServer implements Runnable{
        Socket socket;
        public ReadFroServer(Socket socket) {
            this.socket = socket;
        }
        @Override
        public void run() {
            try {
                 oi = new ObjectInputStream(socket.getInputStream());
                 while(true){
                     MsgInfo mi = (MsgInfo) oi.readObject();
                     Log.d("getmessage",mi.getMes());
                     //Android维护了一个消息池，会从里面复用对象或者创建新的，避免内存的浪费或者触发GC造成卡顿；
                     Message message = Message.obtain();//通过obtain获得
                     message.what = 1;                  //设置消息类型
                     message.obj = mi;
                     handler.sendMessage(message);
                 }
            } catch (IOException | ClassNotFoundException e) {
                throw new RuntimeException(e);
            }


        }
    }
    //发送消息
    class WriteToServer implements  Runnable{
        Socket socket;

        public WriteToServer(Socket socket) {
            this.socket = socket;
        }
        @Override
        public void run() {
            Log.d("sent","mi");
            try {
                oo = new ObjectOutputStream(socket.getOutputStream());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

                try {
                    while(true){
                        String mes = mesqueue.take();
                        String time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(System.currentTimeMillis()));
                        MsgInfo mi = new MsgInfo(time,mes,myid,myname);
                        //Android维护了一个消息池，会从里面复用对象或者创建新的，避免内存的浪费或者触发GC造成卡顿；
                        Message message = Message.obtain();//通过obtain获得
                        message.what = 2;                  //设置消息类型
                        message.obj = mi;
                        handler.sendMessage(message);
                        oo.writeObject(mi);
                        Log.d("sent",mi.getMes());
                        oo.flush();
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
        }
    }


}