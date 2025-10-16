<template>
  <h1 class="text-xl font-bold mb-6 border-b border-gray-600 pb-2">Congés Annuels</h1> 
      <div class="overflow-x-auto">
        <table class="w-full text-left border-collapse">
          <thead>
            <tr class="bg-gray-100">
              <th class="border p-4 font-semibold text-gray-700">Début</th>
              <th class="border p-4 font-semibold text-gray-700">Fin</th>
              <th class="border p-4 font-semibold text-gray-700">Jours restants</th>
              <th class="border p-4 font-semibold text-gray-700">Statut</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="leave in leaves" :key="leave.id" class="border hover:bg-gray-50 transition-colors">
              <td class="border p-4 text-gray-600">{{ leave.start }}</td>
              <td class="border p-4 text-gray-600">{{ leave.end }}</td>
              <td class="border p-4 text-gray-600">{{ leave.remaining }} jours</td>
              <td class="border p-4">
                <span :class="[
                  leave.status === 'Validée' ? 'bg-green-500' : 
                  leave.status === 'En attente' ? 'bg-blue-500' : 
                  'bg-red-600',
                  'text-white px-4 py-2 rounded-lg text-sm font-medium inline-block text-center w-32'
                ]">{{ leave.status }}</span>
              </td>
            </tr>
          </tbody>
        </table>
      </div>

      <div class="flex justify-end mt-6">
      <router-link 
        :to="{ name: 'demande' }" 
        class="bg-blue-01 hover:bg-blue-800 text-white px-6 py-3 rounded-lg transition duration-200 shadow-md text-lg w-60 text-center">
        Nouvelle Demande
      </router-link>
    </div>
 
</template>

<script>
export default {
  name: 'AnnualLeaves',
  data() {
    return {
      leaves: [
        { id: 1, start: '12/11/2023', end: '16/11/2023', remaining: 15, status: 'Validée' },
        { id: 2, start: '10/11/2024', end: '14/11/2024', remaining: 10, status: 'En attente' },
        { id: 3, start: '10/11/2024', end: '18/11/2024', remaining: 5, status: 'Refusée' }
      ]
    }
  }
}
</script>

<style scoped>
/* Styles pour le tableau responsive */
@media (max-width: 768px) {
  table {
    display: block;
    overflow-x: auto;
    white-space: nowrap;
  }
}

/* Animation douce pour les lignes du tableau */
tr {
  transition: background-color 0.2s ease;
}

/* Style cohérent pour les badges de statut */
span {
  display: inline-block;
  min-width: 120px;
  text-align: center;
}
</style>