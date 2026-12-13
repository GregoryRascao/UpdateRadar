import { Routes } from '@angular/router';
import { Dashboard } from './features/dashboard/dashboard';
import { Sources } from './features/sources/sources';

export const routes: Routes = [
    {
        path: '',
        component: Dashboard
    },
    {
        path: 'sources',
        component: Sources,
    }
];
