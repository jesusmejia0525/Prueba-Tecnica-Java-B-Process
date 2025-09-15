import { Component, Input, Output, EventEmitter } from '@angular/core';
import { NgIf } from '@angular/common';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { MatChipsModule } from '@angular/material/chips'; // 👈
import { Task } from '../../models/task.model';

@Component({
  selector: 'app-task-item',
  standalone: true,
  imports: [NgIf, MatIconModule, MatButtonModule, MatChipsModule],
  templateUrl: './task-item.component.html',
  styleUrls: ['./task-item.component.scss']
})
export class TaskItemComponent {
  @Input() task!: Task;
  @Output() delete = new EventEmitter<string>();
  @Output() toggle = new EventEmitter<string>();

  onDelete() {
    this.delete.emit(this.task.id!);
  }

  onToggle() {
    this.toggle.emit(this.task.id!);
  }
}
