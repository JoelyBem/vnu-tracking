<template>
  <div class="container mx-auto p-4">
    <h1 class="text-2xl font-bold text-center mb-4">Congés Annuels</h1>
    <table class="w-full text-left border-collapse">
      <thead>
        <tr class="bg-gray-200">
          <th class="border p-2">Début</th>
          <th class="border p-2">Fin</th>
          <th class="border p-2">Congé restant</th>
          <th class="border p-2">Statut</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="leave in leaves" :key="leave.id" class="border">
          <td class="border p-2">{{ leave.start }}</td>
          <td class="border p-2">{{ leave.end }}</td>
          <td class="border p-2">{{ leave.remaining }}</td>
          <td class="border p-2">
            <span :class="{
              'bg-green-500 text-white px-2 py-1 rounded': leave.status === 'Validée',
              'bg-blue-500 text-white px-2 py-1 rounded': leave.status === 'En attente',
              'bg-red-500 text-white px-2 py-1 rounded': leave.status === 'Refusée'
            }">{{ leave.status }}</span>
          </td>
        </tr>
      </tbody>
    </table>
    <button class="mt-4 bg-teal-500 text-white px-4 py-2 rounded">Nouvelle Demande</button>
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
</style>