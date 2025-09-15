import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';
import { Task } from '../models/task.model';

@Injectable({ providedIn: 'root' })
export class TaskService {
  private storageKey = 'Tasks';
  private tasksSubject = new BehaviorSubject<Task[]>(this.loadFromStorage());
  tasks$ = this.tasksSubject.asObservable();

  private loadFromStorage(): Task[] {
    const raw = localStorage.getItem(this.storageKey);
    return raw ? JSON.parse(raw) : [];
  }

  private saveToStorage(tasks: Task[]) {
    localStorage.setItem(this.storageKey, JSON.stringify(tasks));
  }

  getAll(): Task[] {
    return this.tasksSubject.getValue();
  }

  create(task: Omit<Task, 'id' | 'createdAt'>) {
    const newTask: Task = {
      id: Date.now().toString(),
      createdAt: Date.now(),
      ...task,
    };
    const updated = [newTask, ...this.getAll()];
    this.saveToStorage(updated);
    this.tasksSubject.next(updated);
  }

  update(id: string, patch: Partial<Task>) {
    const updated = this.getAll().map(t =>
      t.id === id ? { ...t, ...patch } : t
    );
    this.saveToStorage(updated);
    this.tasksSubject.next(updated);
  }

  delete(id: string) {
    const updated = this.getAll().filter(t => t.id !== id);
    this.saveToStorage(updated);
    this.tasksSubject.next(updated);
  }

  toggleComplete(id: string) {
    const task = this.getAll().find(t => t.id === id);
    if (task) {
      this.update(id, { completed: !task.completed });
    }
  }
}
