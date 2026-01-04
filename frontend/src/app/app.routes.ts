import { Routes } from '@angular/router';
import { HomeComponent } from './components/home/home.component';
import { BoxesComponent } from './components/box/all/boxes.component';
import { UsersComponent } from './components/users/users.component';
import { BoxDetailComponent as BoxDetailComponent } from './components/box/{id}/box.component';
import { AddBoxComponent } from './components/box/add/add-box.component';
import { MapComponent } from './components/map/map.component';
import { AboutComponent } from './components/about/about.component';
import { LoginComponent } from './components/login/login.component';
import { RegisterComponent } from './components/register/register.component';
import { AuthGuard } from './guard/auth.guard';

export const routes: Routes = [
    {path: '', component : HomeComponent},
    {path: 'about', component : AboutComponent},
    {path: 'box/all', component : BoxesComponent, canActivate: [AuthGuard]},
    {path: 'box/add', component : AddBoxComponent, canActivate: [AuthGuard]},
    {path: 'box/:id', component : BoxDetailComponent, canActivate: [AuthGuard]},
    {path: 'map', component : MapComponent, canActivate: [AuthGuard]},
    {path: 'users', component : UsersComponent, canActivate: [AuthGuard]},
    {path: 'login', component : LoginComponent},
    {path: 'register', component : RegisterComponent},
    { path: '**', redirectTo: '' }
];
