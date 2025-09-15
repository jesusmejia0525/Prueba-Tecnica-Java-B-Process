import { Component } from '@angular/core';
import { AsyncPipe, NgFor, NgIf } from '@angular/common';
import { MatListModule } from '@angular/material/list';
import { TaskService } from '../../services/task.service';
import { TaskItemComponent } from '../task-item/task-item.component';
import { Observable } from 'rxjs';
import { Task } from '../../models/task.model';

@Component({
  selector: 'app-task-list',
  standalone: true,
  imports: [NgIf, NgFor, AsyncPipe, MatListModule, TaskItemComponent],
  templateUrl: './task-list.component.html',
  styleUrls: ['./task-list.component.scss']
})
export class TaskListComponent {
  tasks$!: Observable<Task[]>; 

  constructor(private readonly taskService: TaskService) {

    this.tasks$ = this.taskService.tasks$;
  }

  onDelete(id: string) {
    this.taskService.delete(id);
  }

  onToggle(id: string) {
    this.taskService.toggleComplete(id);
  }
}
