/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lozadaqueuearray;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class QueueArray {
   private Student[]queue;
    private int front, rear, size, capacity;

    public QueueArray(Student[] queue, int front, int rear, int size, int capacity) {
        this.queue = queue;
        this.front = front;
        this.rear = rear;
        this.size = size;
        this.capacity = capacity;
    }
    public boolean isFull(){
        return size == capacity;
    }
    public boolean isEmpty(){
        return size == 0;
    }
    
    
        public void enqueue(Student student){
            if(isFull()){
                System.out.println("Queue is full! cannot add: " + student);
                return;
                
            }
            rear = (rear + 1)% capacity;
            queue[rear] = student;
            size++;
            System.out.println(student + "added to queue: ");
        }
            
            
            
        public void studentdequeue(){
            if (isEmpty()){
                System.out.println("queue is empty! ");
                return;
            }
            Student removed = queue[front];
            front = (front + 1)% capacity;
            size++;
            System.out.println("removed from queue.");
            return;
        }
            
        public void display(){
            if(isEmpty()){
                System.out.println("queue is empty!");
                return;
            
            }
            System.out.println("queue elements:");
            for (int i = 0; i < size; i++){
                int index = (front + i)% capacity;
                System.out.println(queue[index]+"i");
            }
        }
       
    
}