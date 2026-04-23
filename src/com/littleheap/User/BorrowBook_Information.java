package com.littleheap.User;

import javax.swing.JPanel;
import javax.swing.JScrollPane;

import com.littleheap.Book;
import com.littleheap.MainInterface;
import com.littleheap.DataBase.TableOperate;
import com.littleheap.Static.Information;

import java.awt.Color;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.TextArea;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JTextArea;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;

public class BorrowBook_Information extends JPanel implements ActionListener {
	private JButton back;
	private static JTextArea textArea;
	private static JTextArea recommendTextArea;
	private static String info;
	private static String recommendInfo;
	private JTextField tf_number;
	private JLabel lb_number;
	private JButton btn_borrow;
	private JLabel lb_dateoff;
	private JTextField tf_dateoff;
	private JLabel lb_recommend;
	private JPanel recommendPanel;

	/**
	 * Create the panel.
	 */
	public BorrowBook_Information() {
		setBackground(new Color(152, 251, 152));
		setLayout(null);
		
		back = new JButton("\u8FD4\u56DE");
		back.setFont(new Font("����", Font.PLAIN, 26));
		back.setBounds(0, 0, 115, 82);
		add(back);
		back.addActionListener(this);
		
		//�����Լ���б���
		textArea = new JTextArea();
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 18));
		textArea.setBounds(152, 142, 800, 782);
		textArea.setEditable(false);
		
		//�������ö�
		JScrollPane scrollPane = new JScrollPane(textArea);
		scrollPane.setBounds(152, 142, 800, 782);
		scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		add(scrollPane);
		
		lb_number = new JLabel("\u56FE\u4E66\u7F16\u53F7\uFF1A");
		lb_number.setFont(new Font("����", Font.BOLD, 35));
		lb_number.setBounds(152, 39, 185, 55);
		add(lb_number);
		
		tf_number = new JTextField();
		tf_number.setFont(new Font("����", Font.BOLD, 35));
		tf_number.setColumns(10);
		tf_number.setBounds(317, 29, 226, 75);
		add(tf_number);
		
		btn_borrow = new JButton("\u501F\u4E66");
		btn_borrow.setFont(new Font("����", Font.BOLD, 35));
		btn_borrow.setBounds(926, 26, 251, 80);
		add(btn_borrow);
		btn_borrow.addActionListener(this);
		
		lb_dateoff = new JLabel("\u671F\u9650\uFF1A");
		lb_dateoff.setFont(new Font("����", Font.BOLD, 35));
		lb_dateoff.setBounds(575, 39, 185, 55);
		add(lb_dateoff);
		
		tf_dateoff = new JTextField();
		tf_dateoff.setFont(new Font("����", Font.BOLD, 35));
		tf_dateoff.setColumns(10);
		tf_dateoff.setBounds(679, 29, 226, 75);
		add(tf_dateoff);
		
		//�����Ƽ�������
		lb_recommend = new JLabel("\u4E66\u7C4D\u63A8\u8350");
		lb_recommend.setFont(new Font("����", Font.BOLD, 28));
		lb_recommend.setForeground(new Color(139, 69, 19));
		lb_recommend.setBounds(970, 130, 180, 40);
		add(lb_recommend);
		
		//�����Ƽ������ӱ߿�
		recommendPanel = new JPanel();
		recommendPanel.setLayout(null);
		recommendPanel.setBackground(new Color(255, 248, 220));
		recommendPanel.setBorder(new TitledBorder(null, "�����Ƽ�", TitledBorder.LEADING, TitledBorder.TOP, new Font("����", Font.BOLD, 20), new Color(139, 69, 19)));
		recommendPanel.setBounds(970, 170, 300, 750);
		add(recommendPanel);
		
		//�����Ƽ�������б���
		recommendTextArea = new JTextArea();
		recommendTextArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
		recommendTextArea.setEditable(false);
		recommendTextArea.setBackground(new Color(255, 248, 220));
		recommendTextArea.setLineWrap(true);
		recommendTextArea.setWrapStyleWord(true);
		
		//�����Ƽ�������ö�
		JScrollPane recommendScrollPane = new JScrollPane(recommendTextArea);
		recommendScrollPane.setBounds(10, 25, 280, 715);
		recommendScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		recommendScrollPane.setBorder(null);
		recommendPanel.add(recommendScrollPane);
		
		info = "ͼ����     ������     ͼ������                ��������      �۸�     ״̬     ��ȡ��     ��ֹ����\n";
		recommendInfo = "";
		
	}
	
	public static void setTextArea() {
		info = "ͼ����     ������     ͼ������                ��������      �۸�     ״̬     ��ȡ��     ��ֹ����\n";
		
		for(int i=0;i<Information.bookarray.size();i++) {
			info = info+"  "+Information.bookarray.get(i).number+"          ";
			info = info+Information.bookarray.get(i).classnumber+"          ";
			info = info+Information.bookarray.get(i).name;
            for(int j=0;j<(19-Information.bookarray.get(i).name.length());j++) {
            	info = info +" ";
            }			
            info = info+"      "+Information.bookarray.get(i).classname+"        ";
            info = info+Information.bookarray.get(i).price+"      ";
            info = info+Information.bookarray.get(i).state;
            for(int j=0;j<(9-Information.bookarray.get(i).state.length());j++) {
            	info = info +" ";
            }	
            info = info+Information.bookarray.get(i).current;
            for(int j=0;j<(6-Information.bookarray.get(i).current.length());j++) {
            	info = info +" ";
            }	
            info = info+"     "+Information.bookarray.get(i).dateoff+"\n";
            
		}
		textArea.setText(info);
		
		//�����Ƽ�����
		setRecommendArea();
	}
	
	//�����Ƽ�������
	public static void setRecommendArea() {
		ArrayList<Book> recommendBooks = TableOperate.getRecommendBooks(Information.user);
		
		//����û�н�鼮��¼�����ṩ�����Ƽ�
		if(recommendBooks.isEmpty()) {
			recommendBooks = TableOperate.getRandomRecommendBooks();
		}
		
		recommendInfo = "";
		
		if(recommendBooks.isEmpty()) {
			recommendInfo = "��ʱû�����Ƽ�����\n\n�����������ֲ���ͼ�飡";
		} else {
			recommendInfo = "���������Ľ�鼮��¼��\nΪ���������Ƽ����룺\n\n";
			recommendInfo += "================================\n\n";
			
			for(int i=0;i<recommendBooks.size();i++) {
				Book book = recommendBooks.get(i);
				recommendInfo += "【"+(i+1)+"】《"+book.name+"》\n";
				recommendInfo += "    ����ƣ�"+book.classname+"\n";
				//������ʾ������Ϣ���Ϊ�ջ�Ϊnull����ʾ"δ֪"
				String author = book.author;
				if(author == null || author.equals("") || author.equals("null")) {
					author = "δ֪";
				}
				recommendInfo += "    ���룺"+author+"\n";
				recommendInfo += "    ״̣�"+(book.state.equals("in") ? "�ɽ���" : "�ѽ���")+"\n";
				recommendInfo += "    �༶��"+book.number+"\n\n";
				
				if(i >= 9) { //ֻ��ʾǰ10����Ƽ�
					recommendInfo += "... ���м�Ƽ� ...\n";
					break;
				}
			}
			
			recommendInfo += "\n================================\n";
			recommendInfo += "��ʾ���������Ƽ����ɽ���";
		}
		
		recommendTextArea.setText(recommendInfo);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource() == back) {
			//������ذ�ť
			MainInterface.BorrowInfotoBorrow();
		}if(e.getSource() == btn_borrow) {
			//������鰴ť
			//���ж��Ƿ��д���
			if(TableOperate.search_bookname(Information.search_classname, tf_number.getText()).equals("null")) {
				JOptionPane.showMessageDialog(null, "���������Ϣ����", "����ʧ��", JOptionPane.ERROR_MESSAGE);
				tf_number.setText("");
				tf_dateoff.setText("");
			}else {
				//�ж������Ƿ��ѱ����
				if(TableOperate.search_bookstate(Information.search_classname,  tf_number.getText()).equals("in")) {
					TableOperate.borrowBook_Update(Information.search_classname, tf_number.getText(), Information.user, tf_dateoff.getText().toString());
					TableOperate.borrowBook_Insert(Information.search_classname, tf_number.getText(), Information.user, tf_dateoff.getText().toString());
					tf_number.setText("");
					tf_dateoff.setText("");
					//�������º����µ�Ƽ�����
					setRecommendArea();
					MainInterface.BorrowInfotoBorrow();
					MainInterface.BorrowtoUser();
				}else {
					JOptionPane.showMessageDialog(null, "�����ѽ������"+TableOperate.search_bookdateoff(Information.search_classname, tf_number.getText()), "����ʧ��", JOptionPane.ERROR_MESSAGE);
					tf_number.setText("");
					tf_dateoff.setText("");
				}
			}
		}
	}
}
